// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A table verb; declaration order is the order verb lists are emitted in.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DataVerb implements ToQueryParam {
    /** The value {@code "describe"}. */
    public static final DataVerb DESCRIBE = new DataVerb("describe", Value.DESCRIBE);

    /** The value {@code "select"}. */
    public static final DataVerb SELECT = new DataVerb("select", Value.SELECT);

    /** The value {@code "insert"}. */
    public static final DataVerb INSERT = new DataVerb("insert", Value.INSERT);

    /** The value {@code "update"}. */
    public static final DataVerb UPDATE = new DataVerb("update", Value.UPDATE);

    /** The value {@code "delete"}. */
    public static final DataVerb DELETE = new DataVerb("delete", Value.DELETE);

    /** The value {@code "annotate"}. */
    public static final DataVerb ANNOTATE = new DataVerb("annotate", Value.ANNOTATE);

    /** The value {@code "alter"}. */
    public static final DataVerb ALTER = new DataVerb("alter", Value.ALTER);

    /** The value {@code "create"}. */
    public static final DataVerb CREATE = new DataVerb("create", Value.CREATE);

    /** The value {@code "drop"}. */
    public static final DataVerb DROP = new DataVerb("drop", Value.DROP);

    private static final Map<String, DataVerb> constants =
            Map.ofEntries(
                    Map.entry("describe", DESCRIBE),
                    Map.entry("select", SELECT),
                    Map.entry("insert", INSERT),
                    Map.entry("update", UPDATE),
                    Map.entry("delete", DELETE),
                    Map.entry("annotate", ANNOTATE),
                    Map.entry("alter", ALTER),
                    Map.entry("create", CREATE),
                    Map.entry("drop", DROP));

    private final String value;
    private final Value variant;

    private DataVerb(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataVerb holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataVerb of(String value) {
        DataVerb constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataVerb(value, Value._UNKNOWN);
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
                    "unknown DataVerb: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataVerb && Objects.equals(value, ((DataVerb) o).value);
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
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code SELECT} constant. */
        SELECT,
        /** The {@code INSERT} constant. */
        INSERT,
        /** The {@code UPDATE} constant. */
        UPDATE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** The {@code ANNOTATE} constant. */
        ANNOTATE,
        /** The {@code ALTER} constant. */
        ALTER,
        /** The {@code CREATE} constant. */
        CREATE,
        /** The {@code DROP} constant. */
        DROP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code SELECT} constant. */
        SELECT,
        /** The {@code INSERT} constant. */
        INSERT,
        /** The {@code UPDATE} constant. */
        UPDATE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** The {@code ANNOTATE} constant. */
        ANNOTATE,
        /** The {@code ALTER} constant. */
        ALTER,
        /** The {@code CREATE} constant. */
        CREATE,
        /** The {@code DROP} constant. */
        DROP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
