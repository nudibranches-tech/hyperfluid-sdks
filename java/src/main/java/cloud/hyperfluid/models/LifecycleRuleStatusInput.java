// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether a lifecycle rule runs.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LifecycleRuleStatusInput implements ToQueryParam {
    /** The value {@code "enabled"}. */
    public static final LifecycleRuleStatusInput ENABLED =
            new LifecycleRuleStatusInput("enabled", Value.ENABLED);

    /** The value {@code "disabled"}. */
    public static final LifecycleRuleStatusInput DISABLED =
            new LifecycleRuleStatusInput("disabled", Value.DISABLED);

    private static final Map<String, LifecycleRuleStatusInput> constants =
            Map.ofEntries(Map.entry("enabled", ENABLED), Map.entry("disabled", DISABLED));

    private final String value;
    private final Value variant;

    private LifecycleRuleStatusInput(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LifecycleRuleStatusInput holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LifecycleRuleStatusInput of(String value) {
        LifecycleRuleStatusInput constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LifecycleRuleStatusInput(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown LifecycleRuleStatusInput: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LifecycleRuleStatusInput
                && Objects.equals(value, ((LifecycleRuleStatusInput) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code ENABLED} constant. */
        ENABLED,
        /** The {@code DISABLED} constant. */
        DISABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENABLED} constant. */
        ENABLED,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
