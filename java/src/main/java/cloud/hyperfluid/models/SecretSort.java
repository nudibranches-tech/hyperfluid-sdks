// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of the secrets list. A closed vocabulary: the repository maps each variant to a
 * fixed <code>ORDER BY</code> fragment, so caller input never reaches the SQL. No <code>sort</code>
 * keeps the default order, by name.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecretSort implements ToQueryParam {
    /** The value {@code "name"}. */
    public static final SecretSort NAME = new SecretSort("name", Value.NAME);

    /** The value {@code "secret_type"}. */
    public static final SecretSort SECRET_TYPE = new SecretSort("secret_type", Value.SECRET_TYPE);

    /** The value {@code "created_by"}. */
    public static final SecretSort CREATED_BY = new SecretSort("created_by", Value.CREATED_BY);

    /** The value {@code "created_at"}. */
    public static final SecretSort CREATED_AT = new SecretSort("created_at", Value.CREATED_AT);

    private static final Map<String, SecretSort> constants =
            Map.ofEntries(
                    Map.entry("name", NAME),
                    Map.entry("secret_type", SECRET_TYPE),
                    Map.entry("created_by", CREATED_BY),
                    Map.entry("created_at", CREATED_AT));

    private final String value;
    private final Value variant;

    private SecretSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecretSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecretSort of(String value) {
        SecretSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecretSort(value, Value._UNKNOWN);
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
                    "unknown SecretSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecretSort && Objects.equals(value, ((SecretSort) o).value);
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
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code SECRET_TYPE} constant. */
        SECRET_TYPE,
        /** The {@code CREATED_BY} constant. */
        CREATED_BY,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code SECRET_TYPE} constant. */
        SECRET_TYPE,
        /** The {@code CREATED_BY} constant. */
        CREATED_BY,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
