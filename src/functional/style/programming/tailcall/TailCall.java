package functional.style.programming.tailcall;

import java.util.function.Supplier;
import java.util.stream.Stream;

@FunctionalInterface
public interface TailCall<T> extends Supplier<TailCall<T>> {

    default boolean isComplete() {
        return false;
    }

    default T result() {
        throw new UnsupportedOperationException();
    }

    default T process() {
        return Stream.iterate(this, TailCall::get)
                .filter(TailCall::isComplete)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Trampoline did not terminate"))
                .result();
    }

    static <T> TailCall<T> done(T result) {
        return new TerminalCall<T>(result);
    }
}
