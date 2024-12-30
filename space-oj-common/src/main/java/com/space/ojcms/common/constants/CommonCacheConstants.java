package com.space.ojcms.common.constants;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/12/4 16:23
 */
public interface CommonCacheConstants {
    String USER_SIGN_PREFIX = "sign_record:";
    String STAR_LIST_PREFIX = "star_list:";
    String USER_STAR_LIST_PREFIX = "user_star_list:";
    String USER_LOGIN_TOKENS = "login_tokens:";
    String CAPTCHA_CODE_PREFIX = "captcha:";
    String CAPTCHA_KEY_PREFIX = "sys_config:";
    String IDEMPOTENCE_KEY_PREFIX = "idempotence:";
    String RATE_LIMIT_KEY_PREFIX = "rate_limit:";


    String CAPTCHA_KEY = "captcha_key";
    String ARTICLE_TAGS = "article_tag_list";
    String STAR_LIST_QUESTION = STAR_LIST_PREFIX + "question";
    String STAR_LIST_ARTICLE = STAR_LIST_PREFIX + "article";
    String USER_STAR_LIST_QUESTION = USER_STAR_LIST_PREFIX + "question:";
    String USER_STAR_LIST_ARTICLE = USER_STAR_LIST_PREFIX + "article:";
}
