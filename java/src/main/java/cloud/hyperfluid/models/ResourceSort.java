// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The column the resource list can be ordered by. The repository maps each variant to a fixed
 * <code>ORDER BY</code> fragment, so caller input never reaches the SQL. No <code>sort</code> keeps
 * the default: name, case-insensitively, then kind and id.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResourceSort implements ToQueryParam {
    /** The value {@code "name"}. */
    public static final ResourceSort NAME = new ResourceSort("name", Value.NAME);

    /** The value {@code "kind"}. */
    public static final ResourceSort KIND = new ResourceSort("kind", Value.KIND);

    /** The value {@code "status"}. */
    public static final ResourceSort STATUS = new ResourceSort("status", Value.STATUS);

    /** The value {@code "created_at"}. */
    public static final ResourceSort CREATED_AT = new ResourceSort("created_at", Value.CREATED_AT);

    /** The value {@code "updated_at"}. */
    public static final ResourceSort UPDATED_AT = new ResourceSort("updated_at", Value.UPDATED_AT);

    private static final Map<String, ResourceSort> constants =
            Map.ofEntries(
                    Map.entry("name", NAME),
                    Map.entry("kind", KIND),
                    Map.entry("status", STATUS),
                    Map.entry("created_at", CREATED_AT),
                    Map.entry("updated_at", UPDATED_AT));

    private final String value;
    private final Value variant;

    private ResourceSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResourceSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResourceSort of(String value) {
        ResourceSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResourceSort(value, Value._UNKNOWN);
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
                    "unknown ResourceSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResourceSort && Objects.equals(value, ((ResourceSort) o).value);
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
        /** The {@code KIND} constant. */
        KIND,
        /** The {@code STATUS} constant. */
        STATUS,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** The {@code UPDATED_AT} constant. */
        UPDATED_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code KIND} constant. */
        KIND,
        /** The {@code STATUS} constant. */
        STATUS,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** The {@code UPDATED_AT} constant. */
        UPDATED_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
