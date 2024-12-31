package com.space.ojcms.question.judge.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.space.ojcms.common.exceptions.ServiceException;
import com.space.ojcms.model.bo.JudgeCase;
import com.space.ojcms.model.entity.Question;
import com.space.ojcms.model.entity.QuestionSubmit;
import com.space.ojcms.question.judge.codesandbox.CodeSandBoxFactory;
import com.space.ojcms.question.judge.codesandbox.CodeSandBoxProxy;
import com.space.ojcms.question.judge.codesandbox.ICodeSandBox;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeRequest;
import com.space.ojcms.question.judge.codesandbox.model.ExecuteCodeResponse;
import com.space.ojcms.question.judge.codesandbox.model.JudgeInfo;
import com.space.ojcms.question.judge.service.IJudgeService;
import com.space.ojcms.question.judge.strategy.context.JudgeContext;
import com.space.ojcms.question.judge.strategy.manager.JudgeManager;
import com.space.ojcms.question.service.IQuestionService;
import com.space.ojcms.question.service.IQuestionSubmitService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/29 15:24
 */
@Service
@Slf4j
public class JudgeServiceImpl implements IJudgeService {
    @Resource
    IQuestionSubmitService questionSubmitService;

    @Resource
    IQuestionService questionService;

    @Value("${space.codeSandBox}")
    String sandBoxType;

    @Resource
    JudgeManager judgeManager;

    @Override
    public QuestionSubmit doJudge(long questionSubmitId) {
        /* 1.判断答题记录和题目是否存在 */
        QuestionSubmit questionSubmit = questionSubmitService.getById(questionSubmitId);
        if (ObjectUtil.isNull(questionSubmit)) {
            throw new ServiceException("没有找到答题记录");
        }
        Question question = questionService.getById(questionSubmit.getQuestionId());
        if (ObjectUtil.isNull(question)) {
            throw new ServiceException("没有找到题目信息");
        }
        /* 2.判断答题记录是否是【判题中】*/
        if (questionSubmit.getStatus().equals(1)) {
            throw new ServiceException("正在判题，请稍后...");
        }
        /* 3.修改答题记录状态为【判题中】*/
        QuestionSubmit updateSubmit = new QuestionSubmit();
        updateSubmit.setSubmitId(questionSubmitId);
        updateSubmit.setStatus(1);
        questionSubmitService.updateById(updateSubmit);
        /* 4.调用代码沙箱，获取执行结果 */
        /* 利用工厂设计模式（简单工厂），根据参数获取不同的【沙箱对象】*/
        ICodeSandBox sandBox = CodeSandBoxFactory.newInstance(sandBoxType);
        /* 利用代理设计模式（静态代理），增强原有的沙箱方法 */
        CodeSandBoxProxy codeSandBoxProxy = new CodeSandBoxProxy(sandBox);
        /* 构造代码沙箱需要的数据 */
        /* TODO 必须经过JSON处理 */
        List<JudgeCase> judgeCase = JSONUtil.toList(JSONUtil.toJsonStr(question.getJudgeCase()), JudgeCase.class);
        List<String> inputList = judgeCase.stream().map(JudgeCase::getInput).collect(Collectors.toList());
        ExecuteCodeRequest codeRequest = ExecuteCodeRequest.builder()
                .language(questionSubmit.getLanguage())
                .code(questionSubmit.getCode())
                .inputList(inputList)
                .build();
        ExecuteCodeResponse response = codeSandBoxProxy.executeCode(codeRequest);
        /* 5.判题，得到判题信息 */
        JudgeInfo judgeInfo = null;
        /* 编译失败，不走判题流程 */
        if (StrUtil.isNotBlank(response.getMessage()) && (response.getMessage().startsWith("compile error:") || response.getMessage().equals("request forbidden") || response.getMessage().equals("Include prohibit code"))) {
            judgeInfo = new JudgeInfo();
            judgeInfo.setExecuteMessage(response.getMessage());
        }
        /* 编译成功，说明代码是可以执行的，走判题流程 */
        else {
            JudgeContext judgeContext = JudgeContext.builder()
                    .outputList(response.getOutputList())
                    .question(question)
                    .questionSubmit(questionSubmit)
                    .judgeInfo(response.getJudgeInfo())
                    .build();
            judgeInfo = judgeManager.judge(judgeContext);
        }
        /* 6.修改数据库中的判题信息 */
        updateSubmit = new QuestionSubmit();
        updateSubmit.setSubmitId(questionSubmitId);
        updateSubmit.setStatus("success".equalsIgnoreCase(judgeInfo.getExecuteMessage()) ? 2 : 3);
        updateSubmit.setJudgeInfo(JSONUtil.toJsonStr(judgeInfo));
        boolean flag = questionSubmitService.updateById(updateSubmit);
        if (!flag) {
            log.warn("判题异常,更新失败");
            throw new ServiceException("判题异常");
        }
        return questionSubmitService.getById(questionSubmitId);
    }
}
