// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A product whose volumes the catalogue places. The wire form is the variant name (PascalCase, no
 * <code>rename_all</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeProduct implements ToQueryParam {
    /** The value {@code "ContainerApp"}. */
    public static final VolumeProduct CONTAINER_APP =
            new VolumeProduct("ContainerApp", Value.CONTAINER_APP);

    /** The value {@code "ContainerAppShared"}. */
    public static final VolumeProduct CONTAINER_APP_SHARED =
            new VolumeProduct("ContainerAppShared", Value.CONTAINER_APP_SHARED);

    /** The value {@code "ManagedPostgreSQL"}. */
    public static final VolumeProduct MANAGED_POSTGRE_SQL =
            new VolumeProduct("ManagedPostgreSQL", Value.MANAGED_POSTGRE_SQL);

    /** The value {@code "Kafka"}. */
    public static final VolumeProduct KAFKA = new VolumeProduct("Kafka", Value.KAFKA);

    /** The value {@code "Trino"}. */
    public static final VolumeProduct TRINO = new VolumeProduct("Trino", Value.TRINO);

    /** The value {@code "ComputeDockHome"}. */
    public static final VolumeProduct COMPUTE_DOCK_HOME =
            new VolumeProduct("ComputeDockHome", Value.COMPUTE_DOCK_HOME);

    /** The value {@code "NextflowWork"}. */
    public static final VolumeProduct NEXTFLOW_WORK =
            new VolumeProduct("NextflowWork", Value.NEXTFLOW_WORK);

    /** The value {@code "VirtualMachine"}. */
    public static final VolumeProduct VIRTUAL_MACHINE =
            new VolumeProduct("VirtualMachine", Value.VIRTUAL_MACHINE);

    /** The value {@code "DevWorkstation"}. */
    public static final VolumeProduct DEV_WORKSTATION =
            new VolumeProduct("DevWorkstation", Value.DEV_WORKSTATION);

    /** The value {@code "DevWorkstationOci"}. */
    public static final VolumeProduct DEV_WORKSTATION_OCI =
            new VolumeProduct("DevWorkstationOci", Value.DEV_WORKSTATION_OCI);

    /** The value {@code "CiRunner"}. */
    public static final VolumeProduct CI_RUNNER = new VolumeProduct("CiRunner", Value.CI_RUNNER);

    /** The value {@code "VirtualMachineVolume"}. */
    public static final VolumeProduct VIRTUAL_MACHINE_VOLUME =
            new VolumeProduct("VirtualMachineVolume", Value.VIRTUAL_MACHINE_VOLUME);

    /** The value {@code "CodeSession"}. */
    public static final VolumeProduct CODE_SESSION =
            new VolumeProduct("CodeSession", Value.CODE_SESSION);

    private static final Map<String, VolumeProduct> constants =
            Map.ofEntries(
                    Map.entry("ContainerApp", CONTAINER_APP),
                    Map.entry("ContainerAppShared", CONTAINER_APP_SHARED),
                    Map.entry("ManagedPostgreSQL", MANAGED_POSTGRE_SQL),
                    Map.entry("Kafka", KAFKA),
                    Map.entry("Trino", TRINO),
                    Map.entry("ComputeDockHome", COMPUTE_DOCK_HOME),
                    Map.entry("NextflowWork", NEXTFLOW_WORK),
                    Map.entry("VirtualMachine", VIRTUAL_MACHINE),
                    Map.entry("DevWorkstation", DEV_WORKSTATION),
                    Map.entry("DevWorkstationOci", DEV_WORKSTATION_OCI),
                    Map.entry("CiRunner", CI_RUNNER),
                    Map.entry("VirtualMachineVolume", VIRTUAL_MACHINE_VOLUME),
                    Map.entry("CodeSession", CODE_SESSION));

    private final String value;
    private final Value variant;

    private VolumeProduct(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeProduct holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeProduct of(String value) {
        VolumeProduct constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeProduct(value, Value._UNKNOWN);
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
                    "unknown VolumeProduct: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeProduct && Objects.equals(value, ((VolumeProduct) o).value);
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
        /** The {@code CONTAINER_APP_SHARED} constant. */
        CONTAINER_APP_SHARED,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code COMPUTE_DOCK_HOME} constant. */
        COMPUTE_DOCK_HOME,
        /** The {@code NEXTFLOW_WORK} constant. */
        NEXTFLOW_WORK,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code DEV_WORKSTATION_OCI} constant. */
        DEV_WORKSTATION_OCI,
        /** The {@code CI_RUNNER} constant. */
        CI_RUNNER,
        /** The {@code VIRTUAL_MACHINE_VOLUME} constant. */
        VIRTUAL_MACHINE_VOLUME,
        /** The {@code CODE_SESSION} constant. */
        CODE_SESSION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code CONTAINER_APP_SHARED} constant. */
        CONTAINER_APP_SHARED,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code COMPUTE_DOCK_HOME} constant. */
        COMPUTE_DOCK_HOME,
        /** The {@code NEXTFLOW_WORK} constant. */
        NEXTFLOW_WORK,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code DEV_WORKSTATION_OCI} constant. */
        DEV_WORKSTATION_OCI,
        /** The {@code CI_RUNNER} constant. */
        CI_RUNNER,
        /** The {@code VIRTUAL_MACHINE_VOLUME} constant. */
        VIRTUAL_MACHINE_VOLUME,
        /** The {@code CODE_SESSION} constant. */
        CODE_SESSION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
