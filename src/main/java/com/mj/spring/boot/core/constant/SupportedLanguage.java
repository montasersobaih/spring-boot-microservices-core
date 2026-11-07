package com.mj.spring.boot.core.constant;

import com.mj.spring.boot.core.exception.technical.UnSupportedLanguage;
import com.mj.spring.boot.core.utilities.StringUtils;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 06-11-2026
 * @since 1.0.0
 */

public enum SupportedLanguage {

    EN,
    AR,
    FR,
    DE,
    ES;

    public static SupportedLanguage from(String language) {
        try {
            return valueOf(StringUtils.toUpperCase(language));
        } catch (IllegalArgumentException | NullPointerException ex) {
            throw new UnSupportedLanguage();
        }
    }
}
