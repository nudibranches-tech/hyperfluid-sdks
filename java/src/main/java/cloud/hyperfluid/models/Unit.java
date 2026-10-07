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
public final class Unit implements ToQueryParam {
    /** The value {@code "cores"}. */
    public static final Unit CORES = new Unit("cores", Value.CORES);

    /** The value {@code "bytes"}. */
    public static final Unit BYTES = new Unit("bytes", Value.BYTES);

    /** The value {@code "bytes_per_second"}. */
    public static final Unit BYTES_PER_SECOND =
            new Unit("bytes_per_second", Value.BYTES_PER_SECOND);

    /** The value {@code "percent"}. */
    public static final Unit PERCENT = new Unit("percent", Value.PERCENT);

    /** The value {@code "seconds"}. */
    public static final Unit SECONDS = new Unit("seconds", Value.SECONDS);

    /** The value {@code "requests_per_second"}. */
    public static final Unit REQUESTS_PER_SECOND =
            new Unit("requests_per_second", Value.REQUESTS_PER_SECOND);

    /** The value {@code "tokens_per_second"}. */
    public static final Unit TOKENS_PER_SECOND =
            new Unit("tokens_per_second", Value.TOKENS_PER_SECOND);

    /** The value {@code "count"}. */
    public static final Unit COUNT = new Unit("count", Value.COUNT);

    /** The value {@code "ops_per_second"}. */
    public static final Unit OPS_PER_SECOND = new Unit("ops_per_second", Value.OPS_PER_SECOND);

    private static final Map<String, Unit> constants =
            Map.ofEntries(
                    Map.entry("cores", CORES),
                    Map.entry("bytes", BYTES),
                    Map.entry("bytes_per_second", BYTES_PER_SECOND),
                    Map.entry("percent", PERCENT),
                    Map.entry("seconds", SECONDS),
                    Map.entry("requests_per_second", REQUESTS_PER_SECOND),
                    Map.entry("tokens_per_second", TOKENS_PER_SECOND),
                    Map.entry("count", COUNT),
                    Map.entry("ops_per_second", OPS_PER_SECOND));

    private final String value;
    private final Value variant;

    private Unit(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Unit holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Unit of(String value) {
        Unit constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Unit(value, Value._UNKNOWN);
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
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown Unit: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Unit && Objects.equals(value, ((Unit) o).value);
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
        /** The {@code CORES} constant. */
        CORES,
        /** The {@code BYTES} constant. */
        BYTES,
        /** The {@code BYTES_PER_SECOND} constant. */
        BYTES_PER_SECOND,
        /** The {@code PERCENT} constant. */
        PERCENT,
        /** The {@code SECONDS} constant. */
        SECONDS,
        /** The {@code REQUESTS_PER_SECOND} constant. */
        REQUESTS_PER_SECOND,
        /** The {@code TOKENS_PER_SECOND} constant. */
        TOKENS_PER_SECOND,
        /** The {@code COUNT} constant. */
        COUNT,
        /** The {@code OPS_PER_SECOND} constant. */
        OPS_PER_SECOND
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CORES} constant. */
        CORES,
        /** The {@code BYTES} constant. */
        BYTES,
        /** The {@code BYTES_PER_SECOND} constant. */
        BYTES_PER_SECOND,
        /** The {@code PERCENT} constant. */
        PERCENT,
        /** The {@code SECONDS} constant. */
        SECONDS,
        /** The {@code REQUESTS_PER_SECOND} constant. */
        REQUESTS_PER_SECOND,
        /** The {@code TOKENS_PER_SECOND} constant. */
        TOKENS_PER_SECOND,
        /** The {@code COUNT} constant. */
        COUNT,
        /** The {@code OPS_PER_SECOND} constant. */
        OPS_PER_SECOND,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
