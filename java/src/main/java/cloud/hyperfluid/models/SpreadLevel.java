// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How strict spread is on this platform (D12). One setting for the whole platform (chart <code>
 * placement.spread</code>); the wire form is the variant name.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SpreadLevel implements ToQueryParam {
    /** The value {@code "BestEffort"}. */
    public static final SpreadLevel BEST_EFFORT = new SpreadLevel("BestEffort", Value.BEST_EFFORT);

    /** The value {@code "Required"}. */
    public static final SpreadLevel REQUIRED = new SpreadLevel("Required", Value.REQUIRED);

    private static final Map<String, SpreadLevel> constants =
            Map.ofEntries(Map.entry("BestEffort", BEST_EFFORT), Map.entry("Required", REQUIRED));

    private final String value;
    private final Value variant;

    private SpreadLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SpreadLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SpreadLevel of(String value) {
        SpreadLevel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SpreadLevel(value, Value._UNKNOWN);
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
                    "unknown SpreadLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SpreadLevel && Objects.equals(value, ((SpreadLevel) o).value);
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
        /** The {@code BEST_EFFORT} constant. */
        BEST_EFFORT,
        /** The {@code REQUIRED} constant. */
        REQUIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BEST_EFFORT} constant. */
        BEST_EFFORT,
        /** The {@code REQUIRED} constant. */
        REQUIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
