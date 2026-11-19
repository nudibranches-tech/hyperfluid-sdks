// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The kind of a service participating in a link. Constrained to the kinds the ServiceLink
 * controller knows how to resolve into a pod selector + port.
 *
 * <p>Object storage (shared Ceph/RGW) and the Hyperfluid platform control plane are deliberately
 * NOT link kinds: both are effectively always-reachable (object storage is internet-exposed; the
 * platform is a hard runtime dependency), so their egress lives unconditionally in every workload's
 * baseline policy rather than being declared per-link (ADR-0021 §6–§7).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ServiceLinkKind implements ToQueryParam {
    /** The value {@code "Airflow"}. */
    public static final ServiceLinkKind AIRFLOW = new ServiceLinkKind("Airflow", Value.AIRFLOW);

    /** The value {@code "ContainerApp"}. */
    public static final ServiceLinkKind CONTAINER_APP =
            new ServiceLinkKind("ContainerApp", Value.CONTAINER_APP);

    /** The value {@code "HfKeyValueCache"}. */
    public static final ServiceLinkKind HF_KEY_VALUE_CACHE =
            new ServiceLinkKind("HfKeyValueCache", Value.HF_KEY_VALUE_CACHE);

    /** The value {@code "HfRabbitMq"}. */
    public static final ServiceLinkKind HF_RABBIT_MQ =
            new ServiceLinkKind("HfRabbitMq", Value.HF_RABBIT_MQ);

    /** The value {@code "ManagedPostgreSQL"}. */
    public static final ServiceLinkKind MANAGED_POSTGRE_SQL =
            new ServiceLinkKind("ManagedPostgreSQL", Value.MANAGED_POSTGRE_SQL);

    /** The value {@code "Trino"}. */
    public static final ServiceLinkKind TRINO = new ServiceLinkKind("Trino", Value.TRINO);

    /** The value {@code "Kafka"}. */
    public static final ServiceLinkKind KAFKA = new ServiceLinkKind("Kafka", Value.KAFKA);

    /** The value {@code "Pipeline"}. */
    public static final ServiceLinkKind PIPELINE = new ServiceLinkKind("Pipeline", Value.PIPELINE);

    /** The value {@code "HfVirtualMachine"}. */
    public static final ServiceLinkKind HF_VIRTUAL_MACHINE =
            new ServiceLinkKind("HfVirtualMachine", Value.HF_VIRTUAL_MACHINE);

    /** The value {@code "DevWorkstation"}. */
    public static final ServiceLinkKind DEV_WORKSTATION =
            new ServiceLinkKind("DevWorkstation", Value.DEV_WORKSTATION);

    private static final Map<String, ServiceLinkKind> constants =
            Map.ofEntries(
                    Map.entry("Airflow", AIRFLOW),
                    Map.entry("ContainerApp", CONTAINER_APP),
                    Map.entry("HfKeyValueCache", HF_KEY_VALUE_CACHE),
                    Map.entry("HfRabbitMq", HF_RABBIT_MQ),
                    Map.entry("ManagedPostgreSQL", MANAGED_POSTGRE_SQL),
                    Map.entry("Trino", TRINO),
                    Map.entry("Kafka", KAFKA),
                    Map.entry("Pipeline", PIPELINE),
                    Map.entry("HfVirtualMachine", HF_VIRTUAL_MACHINE),
                    Map.entry("DevWorkstation", DEV_WORKSTATION));

    private final String value;
    private final Value variant;

    private ServiceLinkKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ServiceLinkKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ServiceLinkKind of(String value) {
        ServiceLinkKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ServiceLinkKind(value, Value._UNKNOWN);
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
                    "unknown ServiceLinkKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ServiceLinkKind && Objects.equals(value, ((ServiceLinkKind) o).value);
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
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code HF_RABBIT_MQ} constant. */
        HF_RABBIT_MQ,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code HF_VIRTUAL_MACHINE} constant. */
        HF_VIRTUAL_MACHINE,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code HF_RABBIT_MQ} constant. */
        HF_RABBIT_MQ,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code HF_VIRTUAL_MACHINE} constant. */
        HF_VIRTUAL_MACHINE,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
