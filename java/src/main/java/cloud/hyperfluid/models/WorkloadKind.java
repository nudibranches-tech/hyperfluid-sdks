// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What kind of workload a container belongs to, as the operator's inventory classifies it
 * (label-first, then ownerRef-chain — see <code>hf_bin_operator::domain::workload_inventory::owner
 * </code>, P2a). Serialized verbatim (no <code>rename_all</code>) so the wire string is the bare
 * Rust variant name, matching <code>ServiceLinkKind</code>'s own convention — the overlapping
 * variants (<code>ContainerApp</code>, <code>Pipeline</code>, <code>Airflow</code>, <code>Trino
 * </code>, <code>Kafka</code>, <code>ManagedPostgreSQL</code>, <code>HfKeyValueCache</code>) must
 * read identically in the environment-map and the workload-security views for the same resource.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WorkloadKind implements ToQueryParam {
    /** The value {@code "ContainerApp"}. */
    public static final WorkloadKind CONTAINER_APP =
            new WorkloadKind("ContainerApp", Value.CONTAINER_APP);

    /** The value {@code "AppInstance"}. */
    public static final WorkloadKind APP_INSTANCE =
            new WorkloadKind("AppInstance", Value.APP_INSTANCE);

    /** The value {@code "Pipeline"}. */
    public static final WorkloadKind PIPELINE = new WorkloadKind("Pipeline", Value.PIPELINE);

    /** The value {@code "Airflow"}. */
    public static final WorkloadKind AIRFLOW = new WorkloadKind("Airflow", Value.AIRFLOW);

    /** The value {@code "ComputeDock"}. */
    public static final WorkloadKind COMPUTE_DOCK =
            new WorkloadKind("ComputeDock", Value.COMPUTE_DOCK);

    /** The value {@code "DevWorkstation"}. */
    public static final WorkloadKind DEV_WORKSTATION =
            new WorkloadKind("DevWorkstation", Value.DEV_WORKSTATION);

    /** The value {@code "AiAgent"}. */
    public static final WorkloadKind AI_AGENT = new WorkloadKind("AiAgent", Value.AI_AGENT);

    /** The value {@code "Agent"}. */
    public static final WorkloadKind AGENT = new WorkloadKind("Agent", Value.AGENT);

    /** The value {@code "GithubRunner"}. */
    public static final WorkloadKind GITHUB_RUNNER =
            new WorkloadKind("GithubRunner", Value.GITHUB_RUNNER);

    /** The value {@code "ForgejoRunner"}. */
    public static final WorkloadKind FORGEJO_RUNNER =
            new WorkloadKind("ForgejoRunner", Value.FORGEJO_RUNNER);

    /** The value {@code "ModelServing"}. */
    public static final WorkloadKind MODEL_SERVING =
            new WorkloadKind("ModelServing", Value.MODEL_SERVING);

    /** The value {@code "ManagedPostgreSQL"}. */
    public static final WorkloadKind MANAGED_POSTGRE_SQL =
            new WorkloadKind("ManagedPostgreSQL", Value.MANAGED_POSTGRE_SQL);

    /** The value {@code "HfKeyValueCache"}. */
    public static final WorkloadKind HF_KEY_VALUE_CACHE =
            new WorkloadKind("HfKeyValueCache", Value.HF_KEY_VALUE_CACHE);

    /** The value {@code "HfRabbitMq"}. */
    public static final WorkloadKind HF_RABBIT_MQ =
            new WorkloadKind("HfRabbitMq", Value.HF_RABBIT_MQ);

    /** The value {@code "Kafka"}. */
    public static final WorkloadKind KAFKA = new WorkloadKind("Kafka", Value.KAFKA);

    /** The value {@code "Trino"}. */
    public static final WorkloadKind TRINO = new WorkloadKind("Trino", Value.TRINO);

    /** The value {@code "Registry"}. */
    public static final WorkloadKind REGISTRY = new WorkloadKind("Registry", Value.REGISTRY);

    /** The value {@code "Platform"}. */
    public static final WorkloadKind PLATFORM = new WorkloadKind("Platform", Value.PLATFORM);

    /** The value {@code "Other"}. */
    public static final WorkloadKind OTHER = new WorkloadKind("Other", Value.OTHER);

    private static final Map<String, WorkloadKind> constants =
            Map.ofEntries(
                    Map.entry("ContainerApp", CONTAINER_APP),
                    Map.entry("AppInstance", APP_INSTANCE),
                    Map.entry("Pipeline", PIPELINE),
                    Map.entry("Airflow", AIRFLOW),
                    Map.entry("ComputeDock", COMPUTE_DOCK),
                    Map.entry("DevWorkstation", DEV_WORKSTATION),
                    Map.entry("AiAgent", AI_AGENT),
                    Map.entry("Agent", AGENT),
                    Map.entry("GithubRunner", GITHUB_RUNNER),
                    Map.entry("ForgejoRunner", FORGEJO_RUNNER),
                    Map.entry("ModelServing", MODEL_SERVING),
                    Map.entry("ManagedPostgreSQL", MANAGED_POSTGRE_SQL),
                    Map.entry("HfKeyValueCache", HF_KEY_VALUE_CACHE),
                    Map.entry("HfRabbitMq", HF_RABBIT_MQ),
                    Map.entry("Kafka", KAFKA),
                    Map.entry("Trino", TRINO),
                    Map.entry("Registry", REGISTRY),
                    Map.entry("Platform", PLATFORM),
                    Map.entry("Other", OTHER));

    private final String value;
    private final Value variant;

    private WorkloadKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WorkloadKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WorkloadKind of(String value) {
        WorkloadKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WorkloadKind(value, Value._UNKNOWN);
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
                    "unknown WorkloadKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WorkloadKind && Objects.equals(value, ((WorkloadKind) o).value);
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
        /** The {@code APP_INSTANCE} constant. */
        APP_INSTANCE,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code AI_AGENT} constant. */
        AI_AGENT,
        /** The {@code AGENT} constant. */
        AGENT,
        /** The {@code GITHUB_RUNNER} constant. */
        GITHUB_RUNNER,
        /** The {@code FORGEJO_RUNNER} constant. */
        FORGEJO_RUNNER,
        /** The {@code MODEL_SERVING} constant. */
        MODEL_SERVING,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code HF_RABBIT_MQ} constant. */
        HF_RABBIT_MQ,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code REGISTRY} constant. */
        REGISTRY,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code APP_INSTANCE} constant. */
        APP_INSTANCE,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code AI_AGENT} constant. */
        AI_AGENT,
        /** The {@code AGENT} constant. */
        AGENT,
        /** The {@code GITHUB_RUNNER} constant. */
        GITHUB_RUNNER,
        /** The {@code FORGEJO_RUNNER} constant. */
        FORGEJO_RUNNER,
        /** The {@code MODEL_SERVING} constant. */
        MODEL_SERVING,
        /** The {@code MANAGED_POSTGRE_SQL} constant. */
        MANAGED_POSTGRE_SQL,
        /** The {@code HF_KEY_VALUE_CACHE} constant. */
        HF_KEY_VALUE_CACHE,
        /** The {@code HF_RABBIT_MQ} constant. */
        HF_RABBIT_MQ,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code TRINO} constant. */
        TRINO,
        /** The {@code REGISTRY} constant. */
        REGISTRY,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
