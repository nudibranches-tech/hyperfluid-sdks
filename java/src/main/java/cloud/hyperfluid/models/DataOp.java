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
public final class DataOp implements ToQueryParam {
    /** The value {@code "add_entity"}. */
    public static final DataOp ADD_ENTITY = new DataOp("add_entity", Value.ADD_ENTITY);

    /** The value {@code "add_field"}. */
    public static final DataOp ADD_FIELD = new DataOp("add_field", Value.ADD_FIELD);

    /** The value {@code "remove_field"}. */
    public static final DataOp REMOVE_FIELD = new DataOp("remove_field", Value.REMOVE_FIELD);

    /** The value {@code "retype_field"}. */
    public static final DataOp RETYPE_FIELD = new DataOp("retype_field", Value.RETYPE_FIELD);

    private static final Map<String, DataOp> constants =
            Map.ofEntries(
                    Map.entry("add_entity", ADD_ENTITY),
                    Map.entry("add_field", ADD_FIELD),
                    Map.entry("remove_field", REMOVE_FIELD),
                    Map.entry("retype_field", RETYPE_FIELD));

    private final String value;
    private final Value variant;

    private DataOp(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataOp holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataOp of(String value) {
        DataOp constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataOp(value, Value._UNKNOWN);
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
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown DataOp: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataOp && Objects.equals(value, ((DataOp) o).value);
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
        /** The {@code ADD_ENTITY} constant. */
        ADD_ENTITY,
        /** The {@code ADD_FIELD} constant. */
        ADD_FIELD,
        /** The {@code REMOVE_FIELD} constant. */
        REMOVE_FIELD,
        /** The {@code RETYPE_FIELD} constant. */
        RETYPE_FIELD
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ADD_ENTITY} constant. */
        ADD_ENTITY,
        /** The {@code ADD_FIELD} constant. */
        ADD_FIELD,
        /** The {@code REMOVE_FIELD} constant. */
        REMOVE_FIELD,
        /** The {@code RETYPE_FIELD} constant. */
        RETYPE_FIELD,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
