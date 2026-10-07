// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class EgressVerdictDto implements ToQueryParam {
    /** The value {@code "forwarded"}. */
    public static final EgressVerdictDto FORWARDED =
            new EgressVerdictDto("forwarded", Value.FORWARDED);

    /** The value {@code "dropped"}. */
    public static final EgressVerdictDto DROPPED = new EgressVerdictDto("dropped", Value.DROPPED);

    private static final Map<String, EgressVerdictDto> constants =
            Map.ofEntries(Map.entry("forwarded", FORWARDED), Map.entry("dropped", DROPPED));

    private final String value;
    private final Value variant;

    private EgressVerdictDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EgressVerdictDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EgressVerdictDto of(String value) {
        EgressVerdictDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EgressVerdictDto(value, Value._UNKNOWN);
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
                    "unknown EgressVerdictDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EgressVerdictDto && Objects.equals(value, ((EgressVerdictDto) o).value);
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
        /** The {@code FORWARDED} constant. */
        FORWARDED,
        /** The {@code DROPPED} constant. */
        DROPPED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FORWARDED} constant. */
        FORWARDED,
        /** The {@code DROPPED} constant. */
        DROPPED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
