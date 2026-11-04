package com.mj.spring.boot.core.command;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 29-10-2026
 * @since 1.0.0
 */

public interface CommandExecutor {

    <T extends Command<R>, R> R execute(T command);
}
