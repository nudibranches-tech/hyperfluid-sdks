// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of an environment's virtual machine list. A closed vocabulary: the repository
 * maps each variant to a fixed <code>ORDER BY</code> fragment, so caller input never reaches the
 * SQL.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualMachineSort implements ToQueryParam {
    /** The value {@code "name"}. */
    public static final VirtualMachineSort NAME = new VirtualMachineSort("name", Value.NAME);

    /** The value {@code "phase"}. */
    public static final VirtualMachineSort PHASE = new VirtualMachineSort("phase", Value.PHASE);

    /** The value {@code "cpu"}. */
    public static final VirtualMachineSort CPU = new VirtualMachineSort("cpu", Value.CPU);

    /** The value {@code "memory"}. */
    public static final VirtualMachineSort MEMORY = new VirtualMachineSort("memory", Value.MEMORY);

    /** The value {@code "image_key"}. */
    public static final VirtualMachineSort IMAGE_KEY =
            new VirtualMachineSort("image_key", Value.IMAGE_KEY);

    /** The value {@code "ip_address"}. */
    public static final VirtualMachineSort IP_ADDRESS =
            new VirtualMachineSort("ip_address", Value.IP_ADDRESS);

    /** The value {@code "created_at"}. */
    public static final VirtualMachineSort CREATED_AT =
            new VirtualMachineSort("created_at", Value.CREATED_AT);

    private static final Map<String, VirtualMachineSort> constants =
            Map.ofEntries(
                    Map.entry("name", NAME),
                    Map.entry("phase", PHASE),
                    Map.entry("cpu", CPU),
                    Map.entry("memory", MEMORY),
                    Map.entry("image_key", IMAGE_KEY),
                    Map.entry("ip_address", IP_ADDRESS),
                    Map.entry("created_at", CREATED_AT));

    private final String value;
    private final Value variant;

    private VirtualMachineSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualMachineSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualMachineSort of(String value) {
        VirtualMachineSort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualMachineSort(value, Value._UNKNOWN);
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
                    "unknown VirtualMachineSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualMachineSort
                && Objects.equals(value, ((VirtualMachineSort) o).value);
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
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code CPU} constant. */
        CPU,
        /** The {@code MEMORY} constant. */
        MEMORY,
        /** The {@code IMAGE_KEY} constant. */
        IMAGE_KEY,
        /** The {@code IP_ADDRESS} constant. */
        IP_ADDRESS,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code CPU} constant. */
        CPU,
        /** The {@code MEMORY} constant. */
        MEMORY,
        /** The {@code IMAGE_KEY} constant. */
        IMAGE_KEY,
        /** The {@code IP_ADDRESS} constant. */
        IP_ADDRESS,
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
