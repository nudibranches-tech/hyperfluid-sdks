// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a numeric cell is displayed (issue #2959).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ValueFormat implements ToQueryParam {
    /** The value {@code "number"}. */
    public static final ValueFormat NUMBER = new ValueFormat("number", Value.NUMBER);

    /** The value {@code "currency"}. */
    public static final ValueFormat CURRENCY = new ValueFormat("currency", Value.CURRENCY);

    /** The value {@code "percent"}. */
    public static final ValueFormat PERCENT = new ValueFormat("percent", Value.PERCENT);

    /** The value {@code "duration"}. */
    public static final ValueFormat DURATION = new ValueFormat("duration", Value.DURATION);

    private static final Map<String, ValueFormat> constants =
            Map.ofEntries(
                    Map.entry("number", NUMBER),
                    Map.entry("currency", CURRENCY),
                    Map.entry("percent", PERCENT),
                    Map.entry("duration", DURATION));

    private final String value;
    private final Value variant;

    private ValueFormat(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ValueFormat holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ValueFormat of(String value) {
        ValueFormat constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ValueFormat(value, Value._UNKNOWN);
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
                    "unknown ValueFormat: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ValueFormat && Objects.equals(value, ((ValueFormat) o).value);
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
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code CURRENCY} constant. */
        CURRENCY,
        /** The {@code PERCENT} constant. */
        PERCENT,
        /** The {@code DURATION} constant. */
        DURATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code CURRENCY} constant. */
        CURRENCY,
        /** The {@code PERCENT} constant. */
        PERCENT,
        /** The {@code DURATION} constant. */
        DURATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
