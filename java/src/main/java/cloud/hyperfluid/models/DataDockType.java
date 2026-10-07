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
public final class DataDockType implements ToQueryParam {
    /** The value {@code "trino"}. */
    public static final DataDockType TRINO = new DataDockType("trino", Value.TRINO);

    /** The value {@code "object_storage"}. */
    public static final DataDockType OBJECT_STORAGE =
            new DataDockType("object_storage", Value.OBJECT_STORAGE);

    /** The value {@code "s3_gateway"}. */
    public static final DataDockType S3_GATEWAY = new DataDockType("s3_gateway", Value.S3_GATEWAY);

    private static final Map<String, DataDockType> constants =
            Map.ofEntries(
                    Map.entry("trino", TRINO),
                    Map.entry("object_storage", OBJECT_STORAGE),
                    Map.entry("s3_gateway", S3_GATEWAY));

    private final String value;
    private final Value variant;

    private DataDockType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataDockType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataDockType of(String value) {
        DataDockType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataDockType(value, Value._UNKNOWN);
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
                    "unknown DataDockType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataDockType && Objects.equals(value, ((DataDockType) o).value);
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
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code OBJECT_STORAGE} constant. */
        OBJECT_STORAGE,
        /** The {@code S3_GATEWAY} constant. */
        S3_GATEWAY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code OBJECT_STORAGE} constant. */
        OBJECT_STORAGE,
        /** The {@code S3_GATEWAY} constant. */
        S3_GATEWAY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
