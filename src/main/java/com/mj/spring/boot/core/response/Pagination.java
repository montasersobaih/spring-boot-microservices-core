package com.mj.spring.boot.core.response;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

public record Pagination(
        int page,
        int pageSize,
        long totalItems,
        int totalPages
) {}
