// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a volume belongs to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeBackupSourceKind implements ToQueryParam {
    /** The value {@code "ContainerApp"}. */
    public static final VolumeBackupSourceKind CONTAINER_APP =
            new VolumeBackupSourceKind("ContainerApp", Value.CONTAINER_APP);

    /** The value {@code "DevWorkstation"}. */
    public static final VolumeBackupSourceKind DEV_WORKSTATION =
            new VolumeBackupSourceKind("DevWorkstation", Value.DEV_WORKSTATION);

    /** The value {@code "ComputeDock"}. */
    public static final VolumeBackupSourceKind COMPUTE_DOCK =
            new VolumeBackupSourceKind("ComputeDock", Value.COMPUTE_DOCK);

    /** The value {@code "HfVirtualMachine"}. */
    public static final VolumeBackupSourceKind HF_VIRTUAL_MACHINE =
            new VolumeBackupSourceKind("HfVirtualMachine", Value.HF_VIRTUAL_MACHINE);

    /** The value {@code "HfVolume"}. */
    public static final VolumeBackupSourceKind HF_VOLUME =
            new VolumeBackupSourceKind("HfVolume", Value.HF_VOLUME);

    private static final Map<String, VolumeBackupSourceKind> constants =
            Map.ofEntries(
                    Map.entry("ContainerApp", CONTAINER_APP),
                    Map.entry("DevWorkstation", DEV_WORKSTATION),
                    Map.entry("ComputeDock", COMPUTE_DOCK),
                    Map.entry("HfVirtualMachine", HF_VIRTUAL_MACHINE),
                    Map.entry("HfVolume", HF_VOLUME));

    private final String value;
    private final Value variant;

    private VolumeBackupSourceKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeBackupSourceKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeBackupSourceKind of(String value) {
        VolumeBackupSourceKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeBackupSourceKind(value, Value._UNKNOWN);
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
                    "unknown VolumeBackupSourceKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeBackupSourceKind
                && Objects.equals(value, ((VolumeBackupSourceKind) o).value);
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
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code HF_VIRTUAL_MACHINE} constant. */
        HF_VIRTUAL_MACHINE,
        /** The {@code HF_VOLUME} constant. */
        HF_VOLUME
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code HF_VIRTUAL_MACHINE} constant. */
        HF_VIRTUAL_MACHINE,
        /** The {@code HF_VOLUME} constant. */
        HF_VOLUME,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
