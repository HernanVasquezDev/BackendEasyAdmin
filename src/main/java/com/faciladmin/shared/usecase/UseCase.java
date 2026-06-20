package com.faciladmin.shared.usecase;

/**
 * Base contract for all application use cases (Clean Architecture - Application Layer).
 *
 * @param <I> input/command/query type
 * @param <O> output/result type
 */
public interface UseCase<I, O> {

    O execute(I input);
}
