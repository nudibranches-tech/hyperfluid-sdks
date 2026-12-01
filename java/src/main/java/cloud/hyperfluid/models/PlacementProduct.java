// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A product whose workloads are placed. The wire form is the variant name (PascalCase, no <code>
 * rename_all</code>), like <code>VolumeProduct</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlacementProduct implements ToQueryParam {
    /** The value {@code "VirtualMachine"}. */
    public static final PlacementProduct VIRTUAL_MACHINE =
            new PlacementProduct("VirtualMachine", Value.VIRTUAL_MACHINE);

    /** The value {@code "DevWorkstation"}. */
    public static final PlacementProduct DEV_WORKSTATION =
            new PlacementProduct("DevWorkstation", Value.DEV_WORKSTATION);

    /** The value {@code "ContainerApp"}. */
    public static final PlacementProduct CONTAINER_APP =
            new PlacementProduct("ContainerApp", Value.CONTAINER_APP);

    /** The value {@code "ManagedPostgreSQL"}. */
    public static final PlacementProduct MANAGED_POSTGRE_SQL =
            new PlacementProduct("ManagedPostgreSQL", Value.MANAGED_POSTGRE_SQL);

    /** The value {@code "CodeSession"}. */
    public static final PlacementProduct CODE_SESSION =
            new PlacementProduct("CodeSession", Value.CODE_SESSION);

    private static final Map<String, PlacementProduct> constants =
            Map.ofEntries(
                    Map.entry("VirtualMachine", VIRTUAL_MACHINE),
                    Map.entry("DevWorkstation", DEV_WORKSTATION),
                    Map.entry("ContainerApp", CONTAINER_APP),
                    Map.entry("ManagedPostgreSQL", MANAGED_POSTGRE_SQL),
                    Map.entry("CodeSession", CODE_SESSION));

    private final String value;
    private final Value variant;

    private PlacementProduct(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlacementProduct holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlacementProduct of(String value) {
        PlacementProduct constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlacementProduct(value, Value._UNKNOWN);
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
                    "unknown PlacementProduct: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlacementProduct && Objects.equals(value, ((PlacementProduct) o).value);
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
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code CODE_SESSION} constant. */
        CODE_SESSION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code CODE_SESSION} constant. */
        CODE_SESSION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
