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
public final class Engine implements ToQueryParam {
    /** The value {@code "postgresql"}. */
    public static final Engine POSTGRESQL = new Engine("postgresql", Value.POSTGRESQL);

    /** The value {@code "postgis"}. */
    public static final Engine POSTGIS = new Engine("postgis", Value.POSTGIS);

    /** The value {@code "timescaledb"}. */
    public static final Engine TIMESCALEDB = new Engine("timescaledb", Value.TIMESCALEDB);

    private static final Map<String, Engine> constants =
            Map.ofEntries(
                    Map.entry("postgresql", POSTGRESQL),
                    Map.entry("postgis", POSTGIS),
                    Map.entry("timescaledb", TIMESCALEDB));

    private final String value;
    private final Value variant;

    private Engine(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Engine holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Engine of(String value) {
        Engine constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Engine(value, Value._UNKNOWN);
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
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown Engine: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Engine && Objects.equals(value, ((Engine) o).value);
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
        /** The {@code POSTGRESQL} constant. */
        POSTGRESQL,
        /** The {@code POSTGIS} constant. */
        POSTGIS,
        /** The {@code TIMESCALEDB} constant. */
        TIMESCALEDB
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code POSTGRESQL} constant. */
        POSTGRESQL,
        /** The {@code POSTGIS} constant. */
        POSTGIS,
        /** The {@code TIMESCALEDB} constant. */
        TIMESCALEDB,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
