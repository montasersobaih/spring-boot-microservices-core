package com.mj.spring.boot.core.response;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

public record ApiResponse<T>(
        boolean success,
        T data,
        ApiError error,
        ApiMetadata meta
) {

    public ApiResponse(T data) {
        this(true, data, null, null);
    }

    public ApiResponse(T data, ApiMetadata meta) {
        this(true, data, null, meta);
    }

    public ApiResponse(ApiError error) {
        this(false, null, error, null);
    }
}
