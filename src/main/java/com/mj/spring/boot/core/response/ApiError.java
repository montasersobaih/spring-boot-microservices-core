package com.mj.spring.boot.core.response;

import java.util.List;
import org.springframework.http.HttpStatus;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

public record ApiError(
        int code,
        String status,
        List<String> reasons
) {

    public ApiError(HttpStatus httpStatus, String status, List<String> reasons) {
        this(httpStatus.value(), status, reasons);
    }

    public ApiError(HttpStatus httpStatus, List<String> reasons) {
        this(httpStatus.value(), httpStatus.getReasonPhrase(), reasons);
    }
}
