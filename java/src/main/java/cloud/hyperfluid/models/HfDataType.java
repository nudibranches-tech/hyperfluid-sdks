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
public final class HfDataType implements ToQueryParam {
    /** The value {@code "Int"}. */
    public static final HfDataType INT = new HfDataType("Int", Value.INT);

    /** The value {@code "String"}. */
    public static final HfDataType STRING = new HfDataType("String", Value.STRING);

    /** The value {@code "Float"}. */
    public static final HfDataType FLOAT = new HfDataType("Float", Value.FLOAT);

    /** The value {@code "Double"}. */
    public static final HfDataType DOUBLE = new HfDataType("Double", Value.DOUBLE);

    /** The value {@code "Boolean"}. */
    public static final HfDataType BOOLEAN = new HfDataType("Boolean", Value.BOOLEAN);

    /** The value {@code "Date"}. */
    public static final HfDataType DATE = new HfDataType("Date", Value.DATE);

    /** The value {@code "Timestamp"}. */
    public static final HfDataType TIMESTAMP = new HfDataType("Timestamp", Value.TIMESTAMP);

    /** The value {@code "StringArray"}. */
    public static final HfDataType STRING_ARRAY = new HfDataType("StringArray", Value.STRING_ARRAY);

    private static final Map<String, HfDataType> constants =
            Map.ofEntries(
                    Map.entry("Int", INT),
                    Map.entry("String", STRING),
                    Map.entry("Float", FLOAT),
                    Map.entry("Double", DOUBLE),
                    Map.entry("Boolean", BOOLEAN),
                    Map.entry("Date", DATE),
                    Map.entry("Timestamp", TIMESTAMP),
                    Map.entry("StringArray", STRING_ARRAY));

    private final String value;
    private final Value variant;

    private HfDataType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HfDataType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HfDataType of(String value) {
        HfDataType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new HfDataType(value, Value._UNKNOWN);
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
                    "unknown HfDataType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HfDataType && Objects.equals(value, ((HfDataType) o).value);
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
        /** The {@code INT} constant. */
        INT,
        /** The {@code STRING} constant. */
        STRING,
        /** The {@code FLOAT} constant. */
        FLOAT,
        /** The {@code DOUBLE} constant. */
        DOUBLE,
        /** The {@code BOOLEAN} constant. */
        BOOLEAN,
        /** The {@code DATE} constant. */
        DATE,
        /** The {@code TIMESTAMP} constant. */
        TIMESTAMP,
        /** The {@code STRING_ARRAY} constant. */
        STRING_ARRAY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INT} constant. */
        INT,
        /** The {@code STRING} constant. */
        STRING,
        /** The {@code FLOAT} constant. */
        FLOAT,
        /** The {@code DOUBLE} constant. */
        DOUBLE,
        /** The {@code BOOLEAN} constant. */
        BOOLEAN,
        /** The {@code DATE} constant. */
        DATE,
        /** The {@code TIMESTAMP} constant. */
        TIMESTAMP,
        /** The {@code STRING_ARRAY} constant. */
        STRING_ARRAY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
