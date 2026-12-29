// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The per-org sellable feature entitlements.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OrgFeature implements ToQueryParam {
    /** The value {@code "airflow_enabled"}. */
    public static final OrgFeature AIRFLOW_ENABLED =
            new OrgFeature("airflow_enabled", Value.AIRFLOW_ENABLED);

    /** The value {@code "sapience_agent_enabled"}. */
    public static final OrgFeature SAPIENCE_AGENT_ENABLED =
            new OrgFeature("sapience_agent_enabled", Value.SAPIENCE_AGENT_ENABLED);

    /** The value {@code "sapience_resources_enabled"}. */
    public static final OrgFeature SAPIENCE_RESOURCES_ENABLED =
            new OrgFeature("sapience_resources_enabled", Value.SAPIENCE_RESOURCES_ENABLED);

    /** The value {@code "ontology_enabled"}. */
    public static final OrgFeature ONTOLOGY_ENABLED =
            new OrgFeature("ontology_enabled", Value.ONTOLOGY_ENABLED);

    /** The value {@code "alerting_enabled"}. */
    public static final OrgFeature ALERTING_ENABLED =
            new OrgFeature("alerting_enabled", Value.ALERTING_ENABLED);

    /** The value {@code "model_serving_enabled"}. */
    public static final OrgFeature MODEL_SERVING_ENABLED =
            new OrgFeature("model_serving_enabled", Value.MODEL_SERVING_ENABLED);

    /** The value {@code "ci_farm_enabled"}. */
    public static final OrgFeature CI_FARM_ENABLED =
            new OrgFeature("ci_farm_enabled", Value.CI_FARM_ENABLED);

    /** The value {@code "kafka_enabled"}. */
    public static final OrgFeature KAFKA_ENABLED =
            new OrgFeature("kafka_enabled", Value.KAFKA_ENABLED);

    /** The value {@code "scheduled_queries_enabled"}. */
    public static final OrgFeature SCHEDULED_QUERIES_ENABLED =
            new OrgFeature("scheduled_queries_enabled", Value.SCHEDULED_QUERIES_ENABLED);

    /** The value {@code "compute_docks_enabled"}. */
    public static final OrgFeature COMPUTE_DOCKS_ENABLED =
            new OrgFeature("compute_docks_enabled", Value.COMPUTE_DOCKS_ENABLED);

    /** The value {@code "model_catalog_enabled"}. */
    public static final OrgFeature MODEL_CATALOG_ENABLED =
            new OrgFeature("model_catalog_enabled", Value.MODEL_CATALOG_ENABLED);

    /** The value {@code "nextflow_enabled"}. */
    public static final OrgFeature NEXTFLOW_ENABLED =
            new OrgFeature("nextflow_enabled", Value.NEXTFLOW_ENABLED);

    /** The value {@code "virtual_machines_enabled"}. */
    public static final OrgFeature VIRTUAL_MACHINES_ENABLED =
            new OrgFeature("virtual_machines_enabled", Value.VIRTUAL_MACHINES_ENABLED);

    /** The value {@code "decision_models_enabled"}. */
    public static final OrgFeature DECISION_MODELS_ENABLED =
            new OrgFeature("decision_models_enabled", Value.DECISION_MODELS_ENABLED);

    /** The value {@code "object_storage_enabled"}. */
    public static final OrgFeature OBJECT_STORAGE_ENABLED =
            new OrgFeature("object_storage_enabled", Value.OBJECT_STORAGE_ENABLED);

    /** The value {@code "sql_engine_enabled"}. */
    public static final OrgFeature SQL_ENGINE_ENABLED =
            new OrgFeature("sql_engine_enabled", Value.SQL_ENGINE_ENABLED);

    /** The value {@code "tiny_query_enabled"}. */
    public static final OrgFeature TINY_QUERY_ENABLED =
            new OrgFeature("tiny_query_enabled", Value.TINY_QUERY_ENABLED);

    /** The value {@code "dashboards_enabled"}. */
    public static final OrgFeature DASHBOARDS_ENABLED =
            new OrgFeature("dashboards_enabled", Value.DASHBOARDS_ENABLED);

    /** The value {@code "pipelines_enabled"}. */
    public static final OrgFeature PIPELINES_ENABLED =
            new OrgFeature("pipelines_enabled", Value.PIPELINES_ENABLED);

    /** The value {@code "container_apps_enabled"}. */
    public static final OrgFeature CONTAINER_APPS_ENABLED =
            new OrgFeature("container_apps_enabled", Value.CONTAINER_APPS_ENABLED);

    /** The value {@code "registry_enabled"}. */
    public static final OrgFeature REGISTRY_ENABLED =
            new OrgFeature("registry_enabled", Value.REGISTRY_ENABLED);

    /** The value {@code "managed_postgresql_enabled"}. */
    public static final OrgFeature MANAGED_POSTGRESQL_ENABLED =
            new OrgFeature("managed_postgresql_enabled", Value.MANAGED_POSTGRESQL_ENABLED);

    /** The value {@code "kv_cache_enabled"}. */
    public static final OrgFeature KV_CACHE_ENABLED =
            new OrgFeature("kv_cache_enabled", Value.KV_CACHE_ENABLED);

    /** The value {@code "dev_workstations_enabled"}. */
    public static final OrgFeature DEV_WORKSTATIONS_ENABLED =
            new OrgFeature("dev_workstations_enabled", Value.DEV_WORKSTATIONS_ENABLED);

    /** The value {@code "source_control_enabled"}. */
    public static final OrgFeature SOURCE_CONTROL_ENABLED =
            new OrgFeature("source_control_enabled", Value.SOURCE_CONTROL_ENABLED);

    /** The value {@code "ai_gateway_enabled"}. */
    public static final OrgFeature AI_GATEWAY_ENABLED =
            new OrgFeature("ai_gateway_enabled", Value.AI_GATEWAY_ENABLED);

    /** The value {@code "rabbitmq_enabled"}. */
    public static final OrgFeature RABBITMQ_ENABLED =
            new OrgFeature("rabbitmq_enabled", Value.RABBITMQ_ENABLED);

    /** The value {@code "red_team_enabled"}. */
    public static final OrgFeature RED_TEAM_ENABLED =
            new OrgFeature("red_team_enabled", Value.RED_TEAM_ENABLED);

    /** The value {@code "helm_conversion_enabled"}. */
    public static final OrgFeature HELM_CONVERSION_ENABLED =
            new OrgFeature("helm_conversion_enabled", Value.HELM_CONVERSION_ENABLED);

    /** The value {@code "sftp_enabled"}. */
    public static final OrgFeature SFTP_ENABLED =
            new OrgFeature("sftp_enabled", Value.SFTP_ENABLED);

    /** The value {@code "virtual_desktops_enabled"}. */
    public static final OrgFeature VIRTUAL_DESKTOPS_ENABLED =
            new OrgFeature("virtual_desktops_enabled", Value.VIRTUAL_DESKTOPS_ENABLED);

    /** The value {@code "transcription_models_enabled"}. */
    public static final OrgFeature TRANSCRIPTION_MODELS_ENABLED =
            new OrgFeature("transcription_models_enabled", Value.TRANSCRIPTION_MODELS_ENABLED);

    /** The value {@code "argocd_enabled"}. */
    public static final OrgFeature ARGOCD_ENABLED =
            new OrgFeature("argocd_enabled", Value.ARGOCD_ENABLED);

    /** The value {@code "yggdrasil_enabled"}. */
    public static final OrgFeature YGGDRASIL_ENABLED =
            new OrgFeature("yggdrasil_enabled", Value.YGGDRASIL_ENABLED);

    /** The value {@code "user_pools_enabled"}. */
    public static final OrgFeature USER_POOLS_ENABLED =
            new OrgFeature("user_pools_enabled", Value.USER_POOLS_ENABLED);

    /** The value {@code "llm_async_enabled"}. */
    public static final OrgFeature LLM_ASYNC_ENABLED =
            new OrgFeature("llm_async_enabled", Value.LLM_ASYNC_ENABLED);

    /** The value {@code "mcp_gateway_enabled"}. */
    public static final OrgFeature MCP_GATEWAY_ENABLED =
            new OrgFeature("mcp_gateway_enabled", Value.MCP_GATEWAY_ENABLED);

    /** The value {@code "stream_connect_enabled"}. */
    public static final OrgFeature STREAM_CONNECT_ENABLED =
            new OrgFeature("stream_connect_enabled", Value.STREAM_CONNECT_ENABLED);

    /** The value {@code "flink_enabled"}. */
    public static final OrgFeature FLINK_ENABLED =
            new OrgFeature("flink_enabled", Value.FLINK_ENABLED);

    private static final Map<String, OrgFeature> constants =
            Map.ofEntries(
                    Map.entry("airflow_enabled", AIRFLOW_ENABLED),
                    Map.entry("sapience_agent_enabled", SAPIENCE_AGENT_ENABLED),
                    Map.entry("sapience_resources_enabled", SAPIENCE_RESOURCES_ENABLED),
                    Map.entry("ontology_enabled", ONTOLOGY_ENABLED),
                    Map.entry("alerting_enabled", ALERTING_ENABLED),
                    Map.entry("model_serving_enabled", MODEL_SERVING_ENABLED),
                    Map.entry("ci_farm_enabled", CI_FARM_ENABLED),
                    Map.entry("kafka_enabled", KAFKA_ENABLED),
                    Map.entry("scheduled_queries_enabled", SCHEDULED_QUERIES_ENABLED),
                    Map.entry("compute_docks_enabled", COMPUTE_DOCKS_ENABLED),
                    Map.entry("model_catalog_enabled", MODEL_CATALOG_ENABLED),
                    Map.entry("nextflow_enabled", NEXTFLOW_ENABLED),
                    Map.entry("virtual_machines_enabled", VIRTUAL_MACHINES_ENABLED),
                    Map.entry("decision_models_enabled", DECISION_MODELS_ENABLED),
                    Map.entry("object_storage_enabled", OBJECT_STORAGE_ENABLED),
                    Map.entry("sql_engine_enabled", SQL_ENGINE_ENABLED),
                    Map.entry("tiny_query_enabled", TINY_QUERY_ENABLED),
                    Map.entry("dashboards_enabled", DASHBOARDS_ENABLED),
                    Map.entry("pipelines_enabled", PIPELINES_ENABLED),
                    Map.entry("container_apps_enabled", CONTAINER_APPS_ENABLED),
                    Map.entry("registry_enabled", REGISTRY_ENABLED),
                    Map.entry("managed_postgresql_enabled", MANAGED_POSTGRESQL_ENABLED),
                    Map.entry("kv_cache_enabled", KV_CACHE_ENABLED),
                    Map.entry("dev_workstations_enabled", DEV_WORKSTATIONS_ENABLED),
                    Map.entry("source_control_enabled", SOURCE_CONTROL_ENABLED),
                    Map.entry("ai_gateway_enabled", AI_GATEWAY_ENABLED),
                    Map.entry("rabbitmq_enabled", RABBITMQ_ENABLED),
                    Map.entry("red_team_enabled", RED_TEAM_ENABLED),
                    Map.entry("helm_conversion_enabled", HELM_CONVERSION_ENABLED),
                    Map.entry("sftp_enabled", SFTP_ENABLED),
                    Map.entry("virtual_desktops_enabled", VIRTUAL_DESKTOPS_ENABLED),
                    Map.entry("transcription_models_enabled", TRANSCRIPTION_MODELS_ENABLED),
                    Map.entry("argocd_enabled", ARGOCD_ENABLED),
                    Map.entry("yggdrasil_enabled", YGGDRASIL_ENABLED),
                    Map.entry("user_pools_enabled", USER_POOLS_ENABLED),
                    Map.entry("llm_async_enabled", LLM_ASYNC_ENABLED),
                    Map.entry("mcp_gateway_enabled", MCP_GATEWAY_ENABLED),
                    Map.entry("stream_connect_enabled", STREAM_CONNECT_ENABLED),
                    Map.entry("flink_enabled", FLINK_ENABLED));

    private final String value;
    private final Value variant;

    private OrgFeature(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OrgFeature holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OrgFeature of(String value) {
        OrgFeature constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OrgFeature(value, Value._UNKNOWN);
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
                    "unknown OrgFeature: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OrgFeature && Objects.equals(value, ((OrgFeature) o).value);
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
        /** The {@code AIRFLOW_ENABLED} constant. */
        AIRFLOW_ENABLED,
        /** The {@code SAPIENCE_AGENT_ENABLED} constant. */
        SAPIENCE_AGENT_ENABLED,
        /** The {@code SAPIENCE_RESOURCES_ENABLED} constant. */
        SAPIENCE_RESOURCES_ENABLED,
        /** The {@code ONTOLOGY_ENABLED} constant. */
        ONTOLOGY_ENABLED,
        /** The {@code ALERTING_ENABLED} constant. */
        ALERTING_ENABLED,
        /** The {@code MODEL_SERVING_ENABLED} constant. */
        MODEL_SERVING_ENABLED,
        /** The {@code CI_FARM_ENABLED} constant. */
        CI_FARM_ENABLED,
        /** The {@code KAFKA_ENABLED} constant. */
        KAFKA_ENABLED,
        /** The {@code SCHEDULED_QUERIES_ENABLED} constant. */
        SCHEDULED_QUERIES_ENABLED,
        /** The {@code COMPUTE_DOCKS_ENABLED} constant. */
        COMPUTE_DOCKS_ENABLED,
        /** The {@code MODEL_CATALOG_ENABLED} constant. */
        MODEL_CATALOG_ENABLED,
        /** The {@code NEXTFLOW_ENABLED} constant. */
        NEXTFLOW_ENABLED,
        /** The {@code VIRTUAL_MACHINES_ENABLED} constant. */
        VIRTUAL_MACHINES_ENABLED,
        /** The {@code DECISION_MODELS_ENABLED} constant. */
        DECISION_MODELS_ENABLED,
        /** The {@code OBJECT_STORAGE_ENABLED} constant. */
        OBJECT_STORAGE_ENABLED,
        /** The {@code SQL_ENGINE_ENABLED} constant. */
        SQL_ENGINE_ENABLED,
        /** The {@code TINY_QUERY_ENABLED} constant. */
        TINY_QUERY_ENABLED,
        /** The {@code DASHBOARDS_ENABLED} constant. */
        DASHBOARDS_ENABLED,
        /** The {@code PIPELINES_ENABLED} constant. */
        PIPELINES_ENABLED,
        /** The {@code CONTAINER_APPS_ENABLED} constant. */
        CONTAINER_APPS_ENABLED,
        /** The {@code REGISTRY_ENABLED} constant. */
        REGISTRY_ENABLED,
        /** The {@code MANAGED_POSTGRESQL_ENABLED} constant. */
        MANAGED_POSTGRESQL_ENABLED,
        /** The {@code KV_CACHE_ENABLED} constant. */
        KV_CACHE_ENABLED,
        /** The {@code DEV_WORKSTATIONS_ENABLED} constant. */
        DEV_WORKSTATIONS_ENABLED,
        /** The {@code SOURCE_CONTROL_ENABLED} constant. */
        SOURCE_CONTROL_ENABLED,
        /** The {@code AI_GATEWAY_ENABLED} constant. */
        AI_GATEWAY_ENABLED,
        /** The {@code RABBITMQ_ENABLED} constant. */
        RABBITMQ_ENABLED,
        /** The {@code RED_TEAM_ENABLED} constant. */
        RED_TEAM_ENABLED,
        /** The {@code HELM_CONVERSION_ENABLED} constant. */
        HELM_CONVERSION_ENABLED,
        /** The {@code SFTP_ENABLED} constant. */
        SFTP_ENABLED,
        /** The {@code VIRTUAL_DESKTOPS_ENABLED} constant. */
        VIRTUAL_DESKTOPS_ENABLED,
        /** The {@code TRANSCRIPTION_MODELS_ENABLED} constant. */
        TRANSCRIPTION_MODELS_ENABLED,
        /** The {@code ARGOCD_ENABLED} constant. */
        ARGOCD_ENABLED,
        /** The {@code YGGDRASIL_ENABLED} constant. */
        YGGDRASIL_ENABLED,
        /** The {@code USER_POOLS_ENABLED} constant. */
        USER_POOLS_ENABLED,
        /** The {@code LLM_ASYNC_ENABLED} constant. */
        LLM_ASYNC_ENABLED,
        /** The {@code MCP_GATEWAY_ENABLED} constant. */
        MCP_GATEWAY_ENABLED,
        /** The {@code STREAM_CONNECT_ENABLED} constant. */
        STREAM_CONNECT_ENABLED,
        /** The {@code FLINK_ENABLED} constant. */
        FLINK_ENABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AIRFLOW_ENABLED} constant. */
        AIRFLOW_ENABLED,
        /** The {@code SAPIENCE_AGENT_ENABLED} constant. */
        SAPIENCE_AGENT_ENABLED,
        /** The {@code SAPIENCE_RESOURCES_ENABLED} constant. */
        SAPIENCE_RESOURCES_ENABLED,
        /** The {@code ONTOLOGY_ENABLED} constant. */
        ONTOLOGY_ENABLED,
        /** The {@code ALERTING_ENABLED} constant. */
        ALERTING_ENABLED,
        /** The {@code MODEL_SERVING_ENABLED} constant. */
        MODEL_SERVING_ENABLED,
        /** The {@code CI_FARM_ENABLED} constant. */
        CI_FARM_ENABLED,
        /** The {@code KAFKA_ENABLED} constant. */
        KAFKA_ENABLED,
        /** The {@code SCHEDULED_QUERIES_ENABLED} constant. */
        SCHEDULED_QUERIES_ENABLED,
        /** The {@code COMPUTE_DOCKS_ENABLED} constant. */
        COMPUTE_DOCKS_ENABLED,
        /** The {@code MODEL_CATALOG_ENABLED} constant. */
        MODEL_CATALOG_ENABLED,
        /** The {@code NEXTFLOW_ENABLED} constant. */
        NEXTFLOW_ENABLED,
        /** The {@code VIRTUAL_MACHINES_ENABLED} constant. */
        VIRTUAL_MACHINES_ENABLED,
        /** The {@code DECISION_MODELS_ENABLED} constant. */
        DECISION_MODELS_ENABLED,
        /** The {@code OBJECT_STORAGE_ENABLED} constant. */
        OBJECT_STORAGE_ENABLED,
        /** The {@code SQL_ENGINE_ENABLED} constant. */
        SQL_ENGINE_ENABLED,
        /** The {@code TINY_QUERY_ENABLED} constant. */
        TINY_QUERY_ENABLED,
        /** The {@code DASHBOARDS_ENABLED} constant. */
        DASHBOARDS_ENABLED,
        /** The {@code PIPELINES_ENABLED} constant. */
        PIPELINES_ENABLED,
        /** The {@code CONTAINER_APPS_ENABLED} constant. */
        CONTAINER_APPS_ENABLED,
        /** The {@code REGISTRY_ENABLED} constant. */
        REGISTRY_ENABLED,
        /** The {@code MANAGED_POSTGRESQL_ENABLED} constant. */
        MANAGED_POSTGRESQL_ENABLED,
        /** The {@code KV_CACHE_ENABLED} constant. */
        KV_CACHE_ENABLED,
        /** The {@code DEV_WORKSTATIONS_ENABLED} constant. */
        DEV_WORKSTATIONS_ENABLED,
        /** The {@code SOURCE_CONTROL_ENABLED} constant. */
        SOURCE_CONTROL_ENABLED,
        /** The {@code AI_GATEWAY_ENABLED} constant. */
        AI_GATEWAY_ENABLED,
        /** The {@code RABBITMQ_ENABLED} constant. */
        RABBITMQ_ENABLED,
        /** The {@code RED_TEAM_ENABLED} constant. */
        RED_TEAM_ENABLED,
        /** The {@code HELM_CONVERSION_ENABLED} constant. */
        HELM_CONVERSION_ENABLED,
        /** The {@code SFTP_ENABLED} constant. */
        SFTP_ENABLED,
        /** The {@code VIRTUAL_DESKTOPS_ENABLED} constant. */
        VIRTUAL_DESKTOPS_ENABLED,
        /** The {@code TRANSCRIPTION_MODELS_ENABLED} constant. */
        TRANSCRIPTION_MODELS_ENABLED,
        /** The {@code ARGOCD_ENABLED} constant. */
        ARGOCD_ENABLED,
        /** The {@code YGGDRASIL_ENABLED} constant. */
        YGGDRASIL_ENABLED,
        /** The {@code USER_POOLS_ENABLED} constant. */
        USER_POOLS_ENABLED,
        /** The {@code LLM_ASYNC_ENABLED} constant. */
        LLM_ASYNC_ENABLED,
        /** The {@code MCP_GATEWAY_ENABLED} constant. */
        MCP_GATEWAY_ENABLED,
        /** The {@code STREAM_CONNECT_ENABLED} constant. */
        STREAM_CONNECT_ENABLED,
        /** The {@code FLINK_ENABLED} constant. */
        FLINK_ENABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
