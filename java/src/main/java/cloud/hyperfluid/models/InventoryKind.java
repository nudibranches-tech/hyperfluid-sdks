// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class InventoryKind implements ToQueryParam {
    /** The value {@code "container_app"}. */
    public static final InventoryKind CONTAINER_APP =
            new InventoryKind("container_app", Value.CONTAINER_APP);

    /** The value {@code "managed_postgresql"}. */
    public static final InventoryKind MANAGED_POSTGRESQL =
            new InventoryKind("managed_postgresql", Value.MANAGED_POSTGRESQL);

    /** The value {@code "kafka"}. */
    public static final InventoryKind KAFKA = new InventoryKind("kafka", Value.KAFKA);

    /** The value {@code "kv_cache"}. */
    public static final InventoryKind KV_CACHE = new InventoryKind("kv_cache", Value.KV_CACHE);

    /** The value {@code "rabbitmq"}. */
    public static final InventoryKind RABBITMQ = new InventoryKind("rabbitmq", Value.RABBITMQ);

    /** The value {@code "virtual_machine"}. */
    public static final InventoryKind VIRTUAL_MACHINE =
            new InventoryKind("virtual_machine", Value.VIRTUAL_MACHINE);

    /** The value {@code "volume"}. */
    public static final InventoryKind VOLUME = new InventoryKind("volume", Value.VOLUME);

    /** The value {@code "airflow"}. */
    public static final InventoryKind AIRFLOW = new InventoryKind("airflow", Value.AIRFLOW);

    /** The value {@code "nextflow"}. */
    public static final InventoryKind NEXTFLOW = new InventoryKind("nextflow", Value.NEXTFLOW);

    /** The value {@code "app_instance"}. */
    public static final InventoryKind APP_INSTANCE =
            new InventoryKind("app_instance", Value.APP_INSTANCE);

    /** The value {@code "compute_dock"}. */
    public static final InventoryKind COMPUTE_DOCK =
            new InventoryKind("compute_dock", Value.COMPUTE_DOCK);

    /** The value {@code "backup_target"}. */
    public static final InventoryKind BACKUP_TARGET =
            new InventoryKind("backup_target", Value.BACKUP_TARGET);

    /** The value {@code "sql_engine"}. */
    public static final InventoryKind SQL_ENGINE =
            new InventoryKind("sql_engine", Value.SQL_ENGINE);

    /** The value {@code "catalog"}. */
    public static final InventoryKind CATALOG = new InventoryKind("catalog", Value.CATALOG);

    /** The value {@code "registry_project"}. */
    public static final InventoryKind REGISTRY_PROJECT =
            new InventoryKind("registry_project", Value.REGISTRY_PROJECT);

    /** The value {@code "pipeline"}. */
    public static final InventoryKind PIPELINE = new InventoryKind("pipeline", Value.PIPELINE);

    /** The value {@code "scheduled_query"}. */
    public static final InventoryKind SCHEDULED_QUERY =
            new InventoryKind("scheduled_query", Value.SCHEDULED_QUERY);

    /** The value {@code "dashboard"}. */
    public static final InventoryKind DASHBOARD = new InventoryKind("dashboard", Value.DASHBOARD);

    /** The value {@code "ai_agent"}. */
    public static final InventoryKind AI_AGENT = new InventoryKind("ai_agent", Value.AI_AGENT);

    /** The value {@code "dev_workstation"}. */
    public static final InventoryKind DEV_WORKSTATION =
            new InventoryKind("dev_workstation", Value.DEV_WORKSTATION);

    /** The value {@code "code_session"}. */
    public static final InventoryKind CODE_SESSION =
            new InventoryKind("code_session", Value.CODE_SESSION);

    /** The value {@code "model_serving"}. */
    public static final InventoryKind MODEL_SERVING =
            new InventoryKind("model_serving", Value.MODEL_SERVING);

    /** The value {@code "hf_bucket"}. */
    public static final InventoryKind HF_BUCKET = new InventoryKind("hf_bucket", Value.HF_BUCKET);

    /** The value {@code "volume_backup_schedule"}. */
    public static final InventoryKind VOLUME_BACKUP_SCHEDULE =
            new InventoryKind("volume_backup_schedule", Value.VOLUME_BACKUP_SCHEDULE);

    /** The value {@code "github_runner"}. */
    public static final InventoryKind GITHUB_RUNNER =
            new InventoryKind("github_runner", Value.GITHUB_RUNNER);

    /** The value {@code "forgejo_runner"}. */
    public static final InventoryKind FORGEJO_RUNNER =
            new InventoryKind("forgejo_runner", Value.FORGEJO_RUNNER);

    /** The value {@code "user_pool"}. */
    public static final InventoryKind USER_POOL = new InventoryKind("user_pool", Value.USER_POOL);

    /** The value {@code "flink_deployment"}. */
    public static final InventoryKind FLINK_DEPLOYMENT =
            new InventoryKind("flink_deployment", Value.FLINK_DEPLOYMENT);

    /** The value {@code "stream_connector"}. */
    public static final InventoryKind STREAM_CONNECTOR =
            new InventoryKind("stream_connector", Value.STREAM_CONNECTOR);

    private static final Map<String, InventoryKind> constants =
            Map.ofEntries(
                    Map.entry("container_app", CONTAINER_APP),
                    Map.entry("managed_postgresql", MANAGED_POSTGRESQL),
                    Map.entry("kafka", KAFKA),
                    Map.entry("kv_cache", KV_CACHE),
                    Map.entry("rabbitmq", RABBITMQ),
                    Map.entry("virtual_machine", VIRTUAL_MACHINE),
                    Map.entry("volume", VOLUME),
                    Map.entry("airflow", AIRFLOW),
                    Map.entry("nextflow", NEXTFLOW),
                    Map.entry("app_instance", APP_INSTANCE),
                    Map.entry("compute_dock", COMPUTE_DOCK),
                    Map.entry("backup_target", BACKUP_TARGET),
                    Map.entry("sql_engine", SQL_ENGINE),
                    Map.entry("catalog", CATALOG),
                    Map.entry("registry_project", REGISTRY_PROJECT),
                    Map.entry("pipeline", PIPELINE),
                    Map.entry("scheduled_query", SCHEDULED_QUERY),
                    Map.entry("dashboard", DASHBOARD),
                    Map.entry("ai_agent", AI_AGENT),
                    Map.entry("dev_workstation", DEV_WORKSTATION),
                    Map.entry("code_session", CODE_SESSION),
                    Map.entry("model_serving", MODEL_SERVING),
                    Map.entry("hf_bucket", HF_BUCKET),
                    Map.entry("volume_backup_schedule", VOLUME_BACKUP_SCHEDULE),
                    Map.entry("github_runner", GITHUB_RUNNER),
                    Map.entry("forgejo_runner", FORGEJO_RUNNER),
                    Map.entry("user_pool", USER_POOL),
                    Map.entry("flink_deployment", FLINK_DEPLOYMENT),
                    Map.entry("stream_connector", STREAM_CONNECTOR));

    private final String value;
    private final Value variant;

    private InventoryKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InventoryKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InventoryKind of(String value) {
        InventoryKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InventoryKind(value, Value._UNKNOWN);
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
                    "unknown InventoryKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InventoryKind && Objects.equals(value, ((InventoryKind) o).value);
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
        /** The {@code MANAGED_POSTGRESQL} constant. */
        MANAGED_POSTGRESQL,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code KV_CACHE} constant. */
        KV_CACHE,
        /** The {@code RABBITMQ} constant. */
        RABBITMQ,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code VOLUME} constant. */
        VOLUME,
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code NEXTFLOW} constant. */
        NEXTFLOW,
        /** The {@code APP_INSTANCE} constant. */
        APP_INSTANCE,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code BACKUP_TARGET} constant. */
        BACKUP_TARGET,
        /** The {@code SQL_ENGINE} constant. */
        SQL_ENGINE,
        /** The {@code CATALOG} constant. */
        CATALOG,
        /** The {@code REGISTRY_PROJECT} constant. */
        REGISTRY_PROJECT,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code SCHEDULED_QUERY} constant. */
        SCHEDULED_QUERY,
        /** The {@code DASHBOARD} constant. */
        DASHBOARD,
        /** The {@code AI_AGENT} constant. */
        AI_AGENT,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code CODE_SESSION} constant. */
        CODE_SESSION,
        /** The {@code MODEL_SERVING} constant. */
        MODEL_SERVING,
        /** The {@code HF_BUCKET} constant. */
        HF_BUCKET,
        /** The {@code VOLUME_BACKUP_SCHEDULE} constant. */
        VOLUME_BACKUP_SCHEDULE,
        /** The {@code GITHUB_RUNNER} constant. */
        GITHUB_RUNNER,
        /** The {@code FORGEJO_RUNNER} constant. */
        FORGEJO_RUNNER,
        /** The {@code USER_POOL} constant. */
        USER_POOL,
        /** The {@code FLINK_DEPLOYMENT} constant. */
        FLINK_DEPLOYMENT,
        /** The {@code STREAM_CONNECTOR} constant. */
        STREAM_CONNECTOR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRESQL} constant. */
        MANAGED_POSTGRESQL,
        /** The {@code KAFKA} constant. */
        KAFKA,
        /** The {@code KV_CACHE} constant. */
        KV_CACHE,
        /** The {@code RABBITMQ} constant. */
        RABBITMQ,
        /** The {@code VIRTUAL_MACHINE} constant. */
        VIRTUAL_MACHINE,
        /** The {@code VOLUME} constant. */
        VOLUME,
        /** The {@code AIRFLOW} constant. */
        AIRFLOW,
        /** The {@code NEXTFLOW} constant. */
        NEXTFLOW,
        /** The {@code APP_INSTANCE} constant. */
        APP_INSTANCE,
        /** The {@code COMPUTE_DOCK} constant. */
        COMPUTE_DOCK,
        /** The {@code BACKUP_TARGET} constant. */
        BACKUP_TARGET,
        /** The {@code SQL_ENGINE} constant. */
        SQL_ENGINE,
        /** The {@code CATALOG} constant. */
        CATALOG,
        /** The {@code REGISTRY_PROJECT} constant. */
        REGISTRY_PROJECT,
        /** The {@code PIPELINE} constant. */
        PIPELINE,
        /** The {@code SCHEDULED_QUERY} constant. */
        SCHEDULED_QUERY,
        /** The {@code DASHBOARD} constant. */
        DASHBOARD,
        /** The {@code AI_AGENT} constant. */
        AI_AGENT,
        /** The {@code DEV_WORKSTATION} constant. */
        DEV_WORKSTATION,
        /** The {@code CODE_SESSION} constant. */
        CODE_SESSION,
        /** The {@code MODEL_SERVING} constant. */
        MODEL_SERVING,
        /** The {@code HF_BUCKET} constant. */
        HF_BUCKET,
        /** The {@code VOLUME_BACKUP_SCHEDULE} constant. */
        VOLUME_BACKUP_SCHEDULE,
        /** The {@code GITHUB_RUNNER} constant. */
        GITHUB_RUNNER,
        /** The {@code FORGEJO_RUNNER} constant. */
        FORGEJO_RUNNER,
        /** The {@code USER_POOL} constant. */
        USER_POOL,
        /** The {@code FLINK_DEPLOYMENT} constant. */
        FLINK_DEPLOYMENT,
        /** The {@code STREAM_CONNECTOR} constant. */
        STREAM_CONNECTOR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
