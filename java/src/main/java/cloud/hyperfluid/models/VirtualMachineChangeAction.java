// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a principal did to a virtual machine's configuration.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualMachineChangeAction implements ToQueryParam {
    /** The value {@code "hardware_staged"}. */
    public static final VirtualMachineChangeAction HARDWARE_STAGED =
            new VirtualMachineChangeAction("hardware_staged", Value.HARDWARE_STAGED);

    /** The value {@code "layout_staged"}. */
    public static final VirtualMachineChangeAction LAYOUT_STAGED =
            new VirtualMachineChangeAction("layout_staged", Value.LAYOUT_STAGED);

    /** The value {@code "restart_requested"}. */
    public static final VirtualMachineChangeAction RESTART_REQUESTED =
            new VirtualMachineChangeAction("restart_requested", Value.RESTART_REQUESTED);

    /** The value {@code "pending_changes_discarded"}. */
    public static final VirtualMachineChangeAction PENDING_CHANGES_DISCARDED =
            new VirtualMachineChangeAction(
                    "pending_changes_discarded", Value.PENDING_CHANGES_DISCARDED);

    /** The value {@code "root_disk_released"}. */
    public static final VirtualMachineChangeAction ROOT_DISK_RELEASED =
            new VirtualMachineChangeAction("root_disk_released", Value.ROOT_DISK_RELEASED);

    /** The value {@code "desktop_channels_opted_out"}. */
    public static final VirtualMachineChangeAction DESKTOP_CHANNELS_OPTED_OUT =
            new VirtualMachineChangeAction(
                    "desktop_channels_opted_out", Value.DESKTOP_CHANNELS_OPTED_OUT);

    private static final Map<String, VirtualMachineChangeAction> constants =
            Map.ofEntries(
                    Map.entry("hardware_staged", HARDWARE_STAGED),
                    Map.entry("layout_staged", LAYOUT_STAGED),
                    Map.entry("restart_requested", RESTART_REQUESTED),
                    Map.entry("pending_changes_discarded", PENDING_CHANGES_DISCARDED),
                    Map.entry("root_disk_released", ROOT_DISK_RELEASED),
                    Map.entry("desktop_channels_opted_out", DESKTOP_CHANNELS_OPTED_OUT));

    private final String value;
    private final Value variant;

    private VirtualMachineChangeAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualMachineChangeAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualMachineChangeAction of(String value) {
        VirtualMachineChangeAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualMachineChangeAction(value, Value._UNKNOWN);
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
                    "unknown VirtualMachineChangeAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualMachineChangeAction
                && Objects.equals(value, ((VirtualMachineChangeAction) o).value);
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
        /** The {@code HARDWARE_STAGED} constant. */
        HARDWARE_STAGED,
        /** The {@code LAYOUT_STAGED} constant. */
        LAYOUT_STAGED,
        /** The {@code RESTART_REQUESTED} constant. */
        RESTART_REQUESTED,
        /** The {@code PENDING_CHANGES_DISCARDED} constant. */
        PENDING_CHANGES_DISCARDED,
        /** The {@code ROOT_DISK_RELEASED} constant. */
        ROOT_DISK_RELEASED,
        /** The {@code DESKTOP_CHANNELS_OPTED_OUT} constant. */
        DESKTOP_CHANNELS_OPTED_OUT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HARDWARE_STAGED} constant. */
        HARDWARE_STAGED,
        /** The {@code LAYOUT_STAGED} constant. */
        LAYOUT_STAGED,
        /** The {@code RESTART_REQUESTED} constant. */
        RESTART_REQUESTED,
        /** The {@code PENDING_CHANGES_DISCARDED} constant. */
        PENDING_CHANGES_DISCARDED,
        /** The {@code ROOT_DISK_RELEASED} constant. */
        ROOT_DISK_RELEASED,
        /** The {@code DESKTOP_CHANNELS_OPTED_OUT} constant. */
        DESKTOP_CHANNELS_OPTED_OUT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
