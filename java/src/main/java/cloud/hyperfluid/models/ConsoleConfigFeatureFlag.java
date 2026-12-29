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
public final class ConsoleConfigFeatureFlag implements ToQueryParam {
    /** The value {@code "show_demo_banner"}. */
    public static final ConsoleConfigFeatureFlag SHOW_DEMO_BANNER =
            new ConsoleConfigFeatureFlag("show_demo_banner", Value.SHOW_DEMO_BANNER);

    /** The value {@code "airflow_enabled"}. */
    public static final ConsoleConfigFeatureFlag AIRFLOW_ENABLED =
            new ConsoleConfigFeatureFlag("airflow_enabled", Value.AIRFLOW_ENABLED);

    /** The value {@code "show_marketing"}. */
    public static final ConsoleConfigFeatureFlag SHOW_MARKETING =
            new ConsoleConfigFeatureFlag("show_marketing", Value.SHOW_MARKETING);

    /** The value {@code "sapience_agent_enabled"}. */
    public static final ConsoleConfigFeatureFlag SAPIENCE_AGENT_ENABLED =
            new ConsoleConfigFeatureFlag("sapience_agent_enabled", Value.SAPIENCE_AGENT_ENABLED);

    /** The value {@code "sapience_resources_enabled"}. */
    public static final ConsoleConfigFeatureFlag SAPIENCE_RESOURCES_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "sapience_resources_enabled", Value.SAPIENCE_RESOURCES_ENABLED);

    /** The value {@code "ontology_enabled"}. */
    public static final ConsoleConfigFeatureFlag ONTOLOGY_ENABLED =
            new ConsoleConfigFeatureFlag("ontology_enabled", Value.ONTOLOGY_ENABLED);

    /** The value {@code "alerting_enabled"}. */
    public static final ConsoleConfigFeatureFlag ALERTING_ENABLED =
            new ConsoleConfigFeatureFlag("alerting_enabled", Value.ALERTING_ENABLED);

    /** The value {@code "model_serving_enabled"}. */
    public static final ConsoleConfigFeatureFlag MODEL_SERVING_ENABLED =
            new ConsoleConfigFeatureFlag("model_serving_enabled", Value.MODEL_SERVING_ENABLED);

    /** The value {@code "ci_farm_enabled"}. */
    public static final ConsoleConfigFeatureFlag CI_FARM_ENABLED =
            new ConsoleConfigFeatureFlag("ci_farm_enabled", Value.CI_FARM_ENABLED);

    /** The value {@code "kafka_enabled"}. */
    public static final ConsoleConfigFeatureFlag KAFKA_ENABLED =
            new ConsoleConfigFeatureFlag("kafka_enabled", Value.KAFKA_ENABLED);

    /** The value {@code "scheduled_queries_enabled"}. */
    public static final ConsoleConfigFeatureFlag SCHEDULED_QUERIES_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "scheduled_queries_enabled", Value.SCHEDULED_QUERIES_ENABLED);

    /** The value {@code "compute_docks_enabled"}. */
    public static final ConsoleConfigFeatureFlag COMPUTE_DOCKS_ENABLED =
            new ConsoleConfigFeatureFlag("compute_docks_enabled", Value.COMPUTE_DOCKS_ENABLED);

    /** The value {@code "nextflow_enabled"}. */
    public static final ConsoleConfigFeatureFlag NEXTFLOW_ENABLED =
            new ConsoleConfigFeatureFlag("nextflow_enabled", Value.NEXTFLOW_ENABLED);

    /** The value {@code "model_catalog_enabled"}. */
    public static final ConsoleConfigFeatureFlag MODEL_CATALOG_ENABLED =
            new ConsoleConfigFeatureFlag("model_catalog_enabled", Value.MODEL_CATALOG_ENABLED);

    /** The value {@code "virtual_machines_enabled"}. */
    public static final ConsoleConfigFeatureFlag VIRTUAL_MACHINES_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "virtual_machines_enabled", Value.VIRTUAL_MACHINES_ENABLED);

    /** The value {@code "decision_models_enabled"}. */
    public static final ConsoleConfigFeatureFlag DECISION_MODELS_ENABLED =
            new ConsoleConfigFeatureFlag("decision_models_enabled", Value.DECISION_MODELS_ENABLED);

    /** The value {@code "object_storage_enabled"}. */
    public static final ConsoleConfigFeatureFlag OBJECT_STORAGE_ENABLED =
            new ConsoleConfigFeatureFlag("object_storage_enabled", Value.OBJECT_STORAGE_ENABLED);

    /** The value {@code "sql_engine_enabled"}. */
    public static final ConsoleConfigFeatureFlag SQL_ENGINE_ENABLED =
            new ConsoleConfigFeatureFlag("sql_engine_enabled", Value.SQL_ENGINE_ENABLED);

    /** The value {@code "tiny_query_enabled"}. */
    public static final ConsoleConfigFeatureFlag TINY_QUERY_ENABLED =
            new ConsoleConfigFeatureFlag("tiny_query_enabled", Value.TINY_QUERY_ENABLED);

    /** The value {@code "dashboards_enabled"}. */
    public static final ConsoleConfigFeatureFlag DASHBOARDS_ENABLED =
            new ConsoleConfigFeatureFlag("dashboards_enabled", Value.DASHBOARDS_ENABLED);

    /** The value {@code "pipelines_enabled"}. */
    public static final ConsoleConfigFeatureFlag PIPELINES_ENABLED =
            new ConsoleConfigFeatureFlag("pipelines_enabled", Value.PIPELINES_ENABLED);

    /** The value {@code "container_apps_enabled"}. */
    public static final ConsoleConfigFeatureFlag CONTAINER_APPS_ENABLED =
            new ConsoleConfigFeatureFlag("container_apps_enabled", Value.CONTAINER_APPS_ENABLED);

    /** The value {@code "registry_enabled"}. */
    public static final ConsoleConfigFeatureFlag REGISTRY_ENABLED =
            new ConsoleConfigFeatureFlag("registry_enabled", Value.REGISTRY_ENABLED);

    /** The value {@code "managed_postgresql_enabled"}. */
    public static final ConsoleConfigFeatureFlag MANAGED_POSTGRESQL_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "managed_postgresql_enabled", Value.MANAGED_POSTGRESQL_ENABLED);

    /** The value {@code "kv_cache_enabled"}. */
    public static final ConsoleConfigFeatureFlag KV_CACHE_ENABLED =
            new ConsoleConfigFeatureFlag("kv_cache_enabled", Value.KV_CACHE_ENABLED);

    /** The value {@code "dev_workstations_enabled"}. */
    public static final ConsoleConfigFeatureFlag DEV_WORKSTATIONS_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "dev_workstations_enabled", Value.DEV_WORKSTATIONS_ENABLED);

    /** The value {@code "source_control_enabled"}. */
    public static final ConsoleConfigFeatureFlag SOURCE_CONTROL_ENABLED =
            new ConsoleConfigFeatureFlag("source_control_enabled", Value.SOURCE_CONTROL_ENABLED);

    /** The value {@code "ai_gateway_enabled"}. */
    public static final ConsoleConfigFeatureFlag AI_GATEWAY_ENABLED =
            new ConsoleConfigFeatureFlag("ai_gateway_enabled", Value.AI_GATEWAY_ENABLED);

    /** The value {@code "rabbitmq_enabled"}. */
    public static final ConsoleConfigFeatureFlag RABBITMQ_ENABLED =
            new ConsoleConfigFeatureFlag("rabbitmq_enabled", Value.RABBITMQ_ENABLED);

    /** The value {@code "user_pools_enabled"}. */
    public static final ConsoleConfigFeatureFlag USER_POOLS_ENABLED =
            new ConsoleConfigFeatureFlag("user_pools_enabled", Value.USER_POOLS_ENABLED);

    /** The value {@code "red_team_enabled"}. */
    public static final ConsoleConfigFeatureFlag RED_TEAM_ENABLED =
            new ConsoleConfigFeatureFlag("red_team_enabled", Value.RED_TEAM_ENABLED);

    /** The value {@code "helm_conversion_enabled"}. */
    public static final ConsoleConfigFeatureFlag HELM_CONVERSION_ENABLED =
            new ConsoleConfigFeatureFlag("helm_conversion_enabled", Value.HELM_CONVERSION_ENABLED);

    /** The value {@code "sftp_enabled"}. */
    public static final ConsoleConfigFeatureFlag SFTP_ENABLED =
            new ConsoleConfigFeatureFlag("sftp_enabled", Value.SFTP_ENABLED);

    /** The value {@code "virtual_desktops_enabled"}. */
    public static final ConsoleConfigFeatureFlag VIRTUAL_DESKTOPS_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "virtual_desktops_enabled", Value.VIRTUAL_DESKTOPS_ENABLED);

    /** The value {@code "transcription_models_enabled"}. */
    public static final ConsoleConfigFeatureFlag TRANSCRIPTION_MODELS_ENABLED =
            new ConsoleConfigFeatureFlag(
                    "transcription_models_enabled", Value.TRANSCRIPTION_MODELS_ENABLED);

    /** The value {@code "argocd_enabled"}. */
    public static final ConsoleConfigFeatureFlag ARGOCD_ENABLED =
            new ConsoleConfigFeatureFlag("argocd_enabled", Value.ARGOCD_ENABLED);

    /** The value {@code "stream_connect_enabled"}. */
    public static final ConsoleConfigFeatureFlag STREAM_CONNECT_ENABLED =
            new ConsoleConfigFeatureFlag("stream_connect_enabled", Value.STREAM_CONNECT_ENABLED);

    /** The value {@code "flink_enabled"}. */
    public static final ConsoleConfigFeatureFlag FLINK_ENABLED =
            new ConsoleConfigFeatureFlag("flink_enabled", Value.FLINK_ENABLED);

    /** The value {@code "show_signup_page"}. */
    public static final ConsoleConfigFeatureFlag SHOW_SIGNUP_PAGE =
            new ConsoleConfigFeatureFlag("show_signup_page", Value.SHOW_SIGNUP_PAGE);

    /** The value {@code "yggdrasil_enabled"}. */
    public static final ConsoleConfigFeatureFlag YGGDRASIL_ENABLED =
            new ConsoleConfigFeatureFlag("yggdrasil_enabled", Value.YGGDRASIL_ENABLED);

    /** The value {@code "llm_async_enabled"}. */
    public static final ConsoleConfigFeatureFlag LLM_ASYNC_ENABLED =
            new ConsoleConfigFeatureFlag("llm_async_enabled", Value.LLM_ASYNC_ENABLED);

    /** The value {@code "mcp_gateway_enabled"}. */
    public static final ConsoleConfigFeatureFlag MCP_GATEWAY_ENABLED =
            new ConsoleConfigFeatureFlag("mcp_gateway_enabled", Value.MCP_GATEWAY_ENABLED);

    private static final Map<String, ConsoleConfigFeatureFlag> constants =
            Map.ofEntries(
                    Map.entry("show_demo_banner", SHOW_DEMO_BANNER),
                    Map.entry("airflow_enabled", AIRFLOW_ENABLED),
                    Map.entry("show_marketing", SHOW_MARKETING),
                    Map.entry("sapience_agent_enabled", SAPIENCE_AGENT_ENABLED),
                    Map.entry("sapience_resources_enabled", SAPIENCE_RESOURCES_ENABLED),
                    Map.entry("ontology_enabled", ONTOLOGY_ENABLED),
                    Map.entry("alerting_enabled", ALERTING_ENABLED),
                    Map.entry("model_serving_enabled", MODEL_SERVING_ENABLED),
                    Map.entry("ci_farm_enabled", CI_FARM_ENABLED),
                    Map.entry("kafka_enabled", KAFKA_ENABLED),
                    Map.entry("scheduled_queries_enabled", SCHEDULED_QUERIES_ENABLED),
                    Map.entry("compute_docks_enabled", COMPUTE_DOCKS_ENABLED),
                    Map.entry("nextflow_enabled", NEXTFLOW_ENABLED),
                    Map.entry("model_catalog_enabled", MODEL_CATALOG_ENABLED),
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
                    Map.entry("user_pools_enabled", USER_POOLS_ENABLED),
                    Map.entry("red_team_enabled", RED_TEAM_ENABLED),
                    Map.entry("helm_conversion_enabled", HELM_CONVERSION_ENABLED),
                    Map.entry("sftp_enabled", SFTP_ENABLED),
                    Map.entry("virtual_desktops_enabled", VIRTUAL_DESKTOPS_ENABLED),
                    Map.entry("transcription_models_enabled", TRANSCRIPTION_MODELS_ENABLED),
                    Map.entry("argocd_enabled", ARGOCD_ENABLED),
                    Map.entry("stream_connect_enabled", STREAM_CONNECT_ENABLED),
                    Map.entry("flink_enabled", FLINK_ENABLED),
                    Map.entry("show_signup_page", SHOW_SIGNUP_PAGE),
                    Map.entry("yggdrasil_enabled", YGGDRASIL_ENABLED),
                    Map.entry("llm_async_enabled", LLM_ASYNC_ENABLED),
                    Map.entry("mcp_gateway_enabled", MCP_GATEWAY_ENABLED));

    private final String value;
    private final Value variant;

    private ConsoleConfigFeatureFlag(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ConsoleConfigFeatureFlag holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ConsoleConfigFeatureFlag of(String value) {
        ConsoleConfigFeatureFlag constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ConsoleConfigFeatureFlag(value, Value._UNKNOWN);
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
                    "unknown ConsoleConfigFeatureFlag: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ConsoleConfigFeatureFlag
                && Objects.equals(value, ((ConsoleConfigFeatureFlag) o).value);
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
        /** The {@code SHOW_DEMO_BANNER} constant. */
        SHOW_DEMO_BANNER,
        /** The {@code AIRFLOW_ENABLED} constant. */
        AIRFLOW_ENABLED,
        /** The {@code SHOW_MARKETING} constant. */
        SHOW_MARKETING,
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
        /** The {@code NEXTFLOW_ENABLED} constant. */
        NEXTFLOW_ENABLED,
        /** The {@code MODEL_CATALOG_ENABLED} constant. */
        MODEL_CATALOG_ENABLED,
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
        /** The {@code USER_POOLS_ENABLED} constant. */
        USER_POOLS_ENABLED,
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
        /** The {@code STREAM_CONNECT_ENABLED} constant. */
        STREAM_CONNECT_ENABLED,
        /** The {@code FLINK_ENABLED} constant. */
        FLINK_ENABLED,
        /** The {@code SHOW_SIGNUP_PAGE} constant. */
        SHOW_SIGNUP_PAGE,
        /** The {@code YGGDRASIL_ENABLED} constant. */
        YGGDRASIL_ENABLED,
        /** The {@code LLM_ASYNC_ENABLED} constant. */
        LLM_ASYNC_ENABLED,
        /** The {@code MCP_GATEWAY_ENABLED} constant. */
        MCP_GATEWAY_ENABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SHOW_DEMO_BANNER} constant. */
        SHOW_DEMO_BANNER,
        /** The {@code AIRFLOW_ENABLED} constant. */
        AIRFLOW_ENABLED,
        /** The {@code SHOW_MARKETING} constant. */
        SHOW_MARKETING,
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
        /** The {@code NEXTFLOW_ENABLED} constant. */
        NEXTFLOW_ENABLED,
        /** The {@code MODEL_CATALOG_ENABLED} constant. */
        MODEL_CATALOG_ENABLED,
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
        /** The {@code USER_POOLS_ENABLED} constant. */
        USER_POOLS_ENABLED,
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
        /** The {@code STREAM_CONNECT_ENABLED} constant. */
        STREAM_CONNECT_ENABLED,
        /** The {@code FLINK_ENABLED} constant. */
        FLINK_ENABLED,
        /** The {@code SHOW_SIGNUP_PAGE} constant. */
        SHOW_SIGNUP_PAGE,
        /** The {@code YGGDRASIL_ENABLED} constant. */
        YGGDRASIL_ENABLED,
        /** The {@code LLM_ASYNC_ENABLED} constant. */
        LLM_ASYNC_ENABLED,
        /** The {@code MCP_GATEWAY_ENABLED} constant. */
        MCP_GATEWAY_ENABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
