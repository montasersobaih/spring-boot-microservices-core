package com.mj.spring.boot.core.command;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 29-10-2026
 * @since 1.0.0
 */

@FunctionalInterface
public interface CommandHandler<T extends Command<R>, R> {

    R handle(T command);
}
