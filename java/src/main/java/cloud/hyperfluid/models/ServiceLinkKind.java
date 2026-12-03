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
    /**
     * An Airflow environment's task and selected component pods — **consumer only**. The Airflow
     * controller owns their egress policy; a ServiceLink contributes only the target's ingress
     * allow.
     */
    public static final ServiceLinkKind AIRFLOW = new ServiceLinkKind("Airflow", Value.AIRFLOW);

    /**
     * A CaaS workload — consumer or target (target port comes from the target ContainerApp's <code>
     * spec.network.port</code>).
     */
    public static final ServiceLinkKind CONTAINER_APP =
            new ServiceLinkKind("ContainerApp", Value.CONTAINER_APP);

    /** A managed Valkey/Redis cache (<code>:6379</code>). */
    public static final ServiceLinkKind HF_KEY_VALUE_CACHE =
            new ServiceLinkKind("HfKeyValueCache", Value.HF_KEY_VALUE_CACHE);

    /** A managed RabbitMQ broker (<code>:5672</code>, AMQP), ADR-0055. */
    public static final ServiceLinkKind HF_RABBIT_MQ =
            new ServiceLinkKind("HfRabbitMq", Value.HF_RABBIT_MQ);

    /** A managed PostgreSQL database (<code>:5432</code>). */
    public static final ServiceLinkKind MANAGED_POSTGRE_SQL =
            new ServiceLinkKind("ManagedPostgreSQL", Value.MANAGED_POSTGRE_SQL);

    /** A Trino coordinator for a named DataDock instance (<code>:8443</code>, HTTPS). */
    public static final ServiceLinkKind TRINO = new ServiceLinkKind("Trino", Value.TRINO);

    /**
     * A Strimzi-managed Kafka cluster for a named KafkaHfService instance (<code>:9092</code>, the
     * in-cluster plaintext listener).
     */
    public static final ServiceLinkKind KAFKA = new ServiceLinkKind("Kafka", Value.KAFKA);

    /**
     * A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
     * ModelServing, object storage, …); nothing ever connects to a pipeline over the network, so it
     * can never be a link target. The reconciler rejects a link naming <code>Pipeline</code> as its
     * target with a clear condition (ADR-0021 Rollout §4).
     */
    public static final ServiceLinkKind PIPELINE = new ServiceLinkKind("Pipeline", Value.PIPELINE);

    /**
     * A KubeVirt virtual machine (<code>HfVirtualMachine</code>) — consumer or target (ADR-0061).
     * As a target it opens only the ports the VM declares in <code>spec.network.ports</code>, named
     * by <code>targetPortNames</code> or <code>targetPorts</code>; the link never opens a port the
     * VM does not currently declare.
     */
    public static final ServiceLinkKind HF_VIRTUAL_MACHINE =
            new ServiceLinkKind("HfVirtualMachine", Value.HF_VIRTUAL_MACHINE);

    /**
     * A personal dev workstation — **consumer only** (ADR-0061, decision W). Nothing ever connects
     * into a workstation over the network, so a link naming one as its target is refused by the CRD
     * schema and by the reconciler.
     */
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
        /**
         * An Airflow environment's task and selected component pods — **consumer only**. The
         * Airflow controller owns their egress policy; a ServiceLink contributes only the target's
         * ingress allow.
         */
        AIRFLOW,
        /**
         * A CaaS workload — consumer or target (target port comes from the target ContainerApp's
         * <code>spec.network.port</code>).
         */
        CONTAINER_APP,
        /** A managed Valkey/Redis cache (<code>:6379</code>). */
        HF_KEY_VALUE_CACHE,
        /** A managed RabbitMQ broker (<code>:5672</code>, AMQP), ADR-0055. */
        HF_RABBIT_MQ,
        /** A managed PostgreSQL database (<code>:5432</code>). */
        MANAGED_POSTGRE_SQL,
        /** A Trino coordinator for a named DataDock instance (<code>:8443</code>, HTTPS). */
        TRINO,
        /**
         * A Strimzi-managed Kafka cluster for a named KafkaHfService instance (<code>:9092</code>,
         * the in-cluster plaintext listener).
         */
        KAFKA,
        /**
         * A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
         * ModelServing, object storage, …); nothing ever connects to a pipeline over the network,
         * so it can never be a link target. The reconciler rejects a link naming <code>Pipeline
         * </code> as its target with a clear condition (ADR-0021 Rollout §4).
         */
        PIPELINE,
        /**
         * A KubeVirt virtual machine (<code>HfVirtualMachine</code>) — consumer or target
         * (ADR-0061). As a target it opens only the ports the VM declares in <code>
         * spec.network.ports</code>, named by <code>targetPortNames</code> or <code>targetPorts
         * </code>; the link never opens a port the VM does not currently declare.
         */
        HF_VIRTUAL_MACHINE,
        /**
         * A personal dev workstation — **consumer only** (ADR-0061, decision W). Nothing ever
         * connects into a workstation over the network, so a link naming one as its target is
         * refused by the CRD schema and by the reconciler.
         */
        DEV_WORKSTATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /**
         * An Airflow environment's task and selected component pods — **consumer only**. The
         * Airflow controller owns their egress policy; a ServiceLink contributes only the target's
         * ingress allow.
         */
        AIRFLOW,
        /**
         * A CaaS workload — consumer or target (target port comes from the target ContainerApp's
         * <code>spec.network.port</code>).
         */
        CONTAINER_APP,
        /** A managed Valkey/Redis cache (<code>:6379</code>). */
        HF_KEY_VALUE_CACHE,
        /** A managed RabbitMQ broker (<code>:5672</code>, AMQP), ADR-0055. */
        HF_RABBIT_MQ,
        /** A managed PostgreSQL database (<code>:5432</code>). */
        MANAGED_POSTGRE_SQL,
        /** A Trino coordinator for a named DataDock instance (<code>:8443</code>, HTTPS). */
        TRINO,
        /**
         * A Strimzi-managed Kafka cluster for a named KafkaHfService instance (<code>:9092</code>,
         * the in-cluster plaintext listener).
         */
        KAFKA,
        /**
         * A harbor-scoped Pipeline — **consumer only**. A pipeline initiates connections (to Trino,
         * ModelServing, object storage, …); nothing ever connects to a pipeline over the network,
         * so it can never be a link target. The reconciler rejects a link naming <code>Pipeline
         * </code> as its target with a clear condition (ADR-0021 Rollout §4).
         */
        PIPELINE,
        /**
         * A KubeVirt virtual machine (<code>HfVirtualMachine</code>) — consumer or target
         * (ADR-0061). As a target it opens only the ports the VM declares in <code>
         * spec.network.ports</code>, named by <code>targetPortNames</code> or <code>targetPorts
         * </code>; the link never opens a port the VM does not currently declare.
         */
        HF_VIRTUAL_MACHINE,
        /**
         * A personal dev workstation — **consumer only** (ADR-0061, decision W). Nothing ever
         * connects into a workstation over the network, so a link naming one as its target is
         * refused by the CRD schema and by the reconciler.
         */
        DEV_WORKSTATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
