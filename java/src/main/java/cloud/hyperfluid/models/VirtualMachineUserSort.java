// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of a virtual machine's guest user list. A closed vocabulary: the repository maps
 * each variant to a fixed <code>ORDER BY</code> fragment, so caller input never reaches the SQL.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualMachineUserSort implements ToQueryParam {
    /** The value {@code "username"}. */
    public static final VirtualMachineUserSort USERNAME =
            new VirtualMachineUserSort("username", Value.USERNAME);

    /** The value {@code "phase"}. */
    public static final VirtualMachineUserSort PHASE =
            new VirtualMachineUserSort("phase", Value.PHASE);

    /** The value {@code "has_password"}. */
    public static final VirtualMachineUserSort HAS_PASSWORD =
            new VirtualMachineUserSort("has_password", Value.HAS_PASSWORD);

    /** The value {@code "created_at"}. */
    public static final VirtualMachineUserSort CREATED_AT =
            new VirtualMachineUserSort("created_at", Value.CREATED_AT);

    private static final Map<String, VirtualMachineUserSort> constants =
            Map.ofEntries(
                    Map.entry("username", USERNAME),
                    Map.entry("phase", PHASE),
                    Map.entry("has_password", HAS_PASSWORD),
                    Map.entry("created_at", CREATED_AT));

    private final String value;
    private final Value variant;

    private VirtualMachineUserSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualMachineUserSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualMachineUserSort of(String value) {
        VirtualMachineUserSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualMachineUserSort(value, Value._UNKNOWN);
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
                    "unknown VirtualMachineUserSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualMachineUserSort
                && Objects.equals(value, ((VirtualMachineUserSort) o).value);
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
        /** The {@code USERNAME} constant. */
        USERNAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code HAS_PASSWORD} constant. */
        HAS_PASSWORD,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USERNAME} constant. */
        USERNAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code HAS_PASSWORD} constant. */
        HAS_PASSWORD,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
