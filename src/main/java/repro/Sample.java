package repro;

import org.immutables.value.Value;

@Value.Immutable
@Value.Style(overshadowImplementation = true)
public interface Sample<T> {
    T value();

    class Builder<T> extends ImmutableSample.Builder<T> {
    }

    static <T> Builder<T> builder() {
        return new Builder<>();
    }
}
