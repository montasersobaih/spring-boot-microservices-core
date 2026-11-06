package com.mj.spring.boot.core.constant;

import com.mj.spring.boot.core.exception.UnSupportedLanguage;
import java.util.Optional;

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
        return Optional.ofNullable(language)
                .map(String::toUpperCase)
                .map(SupportedLanguage::valueOf)
                .orElseThrow(UnSupportedLanguage::new);
    }
}
