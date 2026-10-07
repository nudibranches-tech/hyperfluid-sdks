// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Type of resource being accessed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecurityResourceType implements ToQueryParam {
    /** The value {@code "catalog"}. */
    public static final SecurityResourceType CATALOG =
            new SecurityResourceType("catalog", Value.CATALOG);

    /** The value {@code "schema"}. */
    public static final SecurityResourceType SCHEMA =
            new SecurityResourceType("schema", Value.SCHEMA);

    /** The value {@code "table"}. */
    public static final SecurityResourceType TABLE = new SecurityResourceType("table", Value.TABLE);

    /** The value {@code "column"}. */
    public static final SecurityResourceType COLUMN =
            new SecurityResourceType("column", Value.COLUMN);

    private static final Map<String, SecurityResourceType> constants =
            Map.ofEntries(
                    Map.entry("catalog", CATALOG),
                    Map.entry("schema", SCHEMA),
                    Map.entry("table", TABLE),
                    Map.entry("column", COLUMN));

    private final String value;
    private final Value variant;

    private SecurityResourceType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecurityResourceType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecurityResourceType of(String value) {
        SecurityResourceType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecurityResourceType(value, Value._UNKNOWN);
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
                    "unknown SecurityResourceType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecurityResourceType
                && Objects.equals(value, ((SecurityResourceType) o).value);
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
        /** The {@code CATALOG} constant. */
        CATALOG,
        /** The {@code SCHEMA} constant. */
        SCHEMA,
        /** The {@code TABLE} constant. */
        TABLE,
        /** The {@code COLUMN} constant. */
        COLUMN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CATALOG} constant. */
        CATALOG,
        /** The {@code SCHEMA} constant. */
        SCHEMA,
        /** The {@code TABLE} constant. */
        TABLE,
        /** The {@code COLUMN} constant. */
        COLUMN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
