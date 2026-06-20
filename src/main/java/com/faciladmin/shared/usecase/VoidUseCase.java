package com.faciladmin.shared.usecase;

/**
 * Base contract for use cases that do not return a meaningful result.
 *
 * @param <I> input/command type
 */
public interface VoidUseCase<I> {

    void execute(I input);
}
