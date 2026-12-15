// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of an environment's volume list. A closed vocabulary: the repository maps each
 * variant to a fixed <code>ORDER BY</code> fragment, so caller input never reaches the SQL.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeSort implements ToQueryParam {
    /** The value {@code "name"}. */
    public static final VolumeSort NAME = new VolumeSort("name", Value.NAME);

    /** The value {@code "size_gib"}. */
    public static final VolumeSort SIZE_GIB = new VolumeSort("size_gib", Value.SIZE_GIB);

    /** The value {@code "phase"}. */
    public static final VolumeSort PHASE = new VolumeSort("phase", Value.PHASE);

    /** The value {@code "created_at"}. */
    public static final VolumeSort CREATED_AT = new VolumeSort("created_at", Value.CREATED_AT);

    private static final Map<String, VolumeSort> constants =
            Map.ofEntries(
                    Map.entry("name", NAME),
                    Map.entry("size_gib", SIZE_GIB),
                    Map.entry("phase", PHASE),
                    Map.entry("created_at", CREATED_AT));

    private final String value;
    private final Value variant;

    private VolumeSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeSort of(String value) {
        VolumeSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeSort(value, Value._UNKNOWN);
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
                    "unknown VolumeSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeSort && Objects.equals(value, ((VolumeSort) o).value);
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
        /** The {@code SIZE_GIB} constant. */
        SIZE_GIB,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code SIZE_GIB} constant. */
        SIZE_GIB,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
