package com.space.ojcms.question.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.space.ojcms.model.dto.question.QuestionQueryDto;
import com.space.ojcms.model.entity.Question;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【question(题目信息表)】的数据库操作Mapper
* @createDate 2024-11-16 09:35:05
* @Entity com.space.ojcms.model.entity.Question
*/
public interface QuestionMapper extends BaseMapper<Question> {

    List<Question> selectQuestionList(@Param("dto") QuestionQueryDto dto);
}




