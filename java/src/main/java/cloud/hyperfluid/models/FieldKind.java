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
public final class FieldKind implements ToQueryParam {
    /** The value {@code "string"}. */
    public static final FieldKind STRING = new FieldKind("string", Value.STRING);

    /** The value {@code "text"}. */
    public static final FieldKind TEXT = new FieldKind("text", Value.TEXT);

    /** The value {@code "integer"}. */
    public static final FieldKind INTEGER = new FieldKind("integer", Value.INTEGER);

    /** The value {@code "number"}. */
    public static final FieldKind NUMBER = new FieldKind("number", Value.NUMBER);

    /** The value {@code "boolean"}. */
    public static final FieldKind BOOLEAN = new FieldKind("boolean", Value.BOOLEAN);

    /** The value {@code "date"}. */
    public static final FieldKind DATE = new FieldKind("date", Value.DATE);

    /** The value {@code "datetime"}. */
    public static final FieldKind DATETIME = new FieldKind("datetime", Value.DATETIME);

    /** The value {@code "enum"}. */
    public static final FieldKind ENUM = new FieldKind("enum", Value.ENUM);

    /** The value {@code "ref"}. */
    public static final FieldKind REF = new FieldKind("ref", Value.REF);

    private static final Map<String, FieldKind> constants =
            Map.ofEntries(
                    Map.entry("string", STRING),
                    Map.entry("text", TEXT),
                    Map.entry("integer", INTEGER),
                    Map.entry("number", NUMBER),
                    Map.entry("boolean", BOOLEAN),
                    Map.entry("date", DATE),
                    Map.entry("datetime", DATETIME),
                    Map.entry("enum", ENUM),
                    Map.entry("ref", REF));

    private final String value;
    private final Value variant;

    private FieldKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FieldKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FieldKind of(String value) {
        FieldKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FieldKind(value, Value._UNKNOWN);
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
                    "unknown FieldKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FieldKind && Objects.equals(value, ((FieldKind) o).value);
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
        /** The {@code STRING} constant. */
        STRING,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code INTEGER} constant. */
        INTEGER,
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code BOOLEAN} constant. */
        BOOLEAN,
        /** The {@code DATE} constant. */
        DATE,
        /** The {@code DATETIME} constant. */
        DATETIME,
        /** The {@code ENUM} constant. */
        ENUM,
        /** The {@code REF} constant. */
        REF
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code STRING} constant. */
        STRING,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code INTEGER} constant. */
        INTEGER,
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code BOOLEAN} constant. */
        BOOLEAN,
        /** The {@code DATE} constant. */
        DATE,
        /** The {@code DATETIME} constant. */
        DATETIME,
        /** The {@code ENUM} constant. */
        ENUM,
        /** The {@code REF} constant. */
        REF,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
