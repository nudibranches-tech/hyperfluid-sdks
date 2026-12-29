// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The per-org sellable feature entitlements.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<OrgFeature>))]
public readonly partial record struct OrgFeature(string Value) : IStringEnum<OrgFeature>
{
    /// <summary><c>airflow_enabled</c></summary>
    public static OrgFeature AirflowEnabled { get; } = new("airflow_enabled");

    /// <summary><c>sapience_agent_enabled</c></summary>
    public static OrgFeature SapienceAgentEnabled { get; } = new("sapience_agent_enabled");

    /// <summary><c>sapience_resources_enabled</c></summary>
    public static OrgFeature SapienceResourcesEnabled { get; } = new("sapience_resources_enabled");

    /// <summary><c>ontology_enabled</c></summary>
    public static OrgFeature OntologyEnabled { get; } = new("ontology_enabled");

    /// <summary><c>alerting_enabled</c></summary>
    public static OrgFeature AlertingEnabled { get; } = new("alerting_enabled");

    /// <summary><c>model_serving_enabled</c></summary>
    public static OrgFeature ModelServingEnabled { get; } = new("model_serving_enabled");

    /// <summary><c>ci_farm_enabled</c></summary>
    public static OrgFeature CiFarmEnabled { get; } = new("ci_farm_enabled");

    /// <summary><c>kafka_enabled</c></summary>
    public static OrgFeature KafkaEnabled { get; } = new("kafka_enabled");

    /// <summary><c>scheduled_queries_enabled</c></summary>
    public static OrgFeature ScheduledQueriesEnabled { get; } = new("scheduled_queries_enabled");

    /// <summary><c>compute_docks_enabled</c></summary>
    public static OrgFeature ComputeDocksEnabled { get; } = new("compute_docks_enabled");

    /// <summary><c>model_catalog_enabled</c></summary>
    public static OrgFeature ModelCatalogEnabled { get; } = new("model_catalog_enabled");

    /// <summary><c>nextflow_enabled</c></summary>
    public static OrgFeature NextflowEnabled { get; } = new("nextflow_enabled");

    /// <summary><c>virtual_machines_enabled</c></summary>
    public static OrgFeature VirtualMachinesEnabled { get; } = new("virtual_machines_enabled");

    /// <summary><c>decision_models_enabled</c></summary>
    public static OrgFeature DecisionModelsEnabled { get; } = new("decision_models_enabled");

    /// <summary><c>object_storage_enabled</c></summary>
    public static OrgFeature ObjectStorageEnabled { get; } = new("object_storage_enabled");

    /// <summary><c>sql_engine_enabled</c></summary>
    public static OrgFeature SqlEngineEnabled { get; } = new("sql_engine_enabled");

    /// <summary><c>tiny_query_enabled</c></summary>
    public static OrgFeature TinyQueryEnabled { get; } = new("tiny_query_enabled");

    /// <summary><c>dashboards_enabled</c></summary>
    public static OrgFeature DashboardsEnabled { get; } = new("dashboards_enabled");

    /// <summary><c>pipelines_enabled</c></summary>
    public static OrgFeature PipelinesEnabled { get; } = new("pipelines_enabled");

    /// <summary><c>container_apps_enabled</c></summary>
    public static OrgFeature ContainerAppsEnabled { get; } = new("container_apps_enabled");

    /// <summary><c>registry_enabled</c></summary>
    public static OrgFeature RegistryEnabled { get; } = new("registry_enabled");

    /// <summary><c>managed_postgresql_enabled</c></summary>
    public static OrgFeature ManagedPostgresqlEnabled { get; } = new("managed_postgresql_enabled");

    /// <summary><c>kv_cache_enabled</c></summary>
    public static OrgFeature KvCacheEnabled { get; } = new("kv_cache_enabled");

    /// <summary><c>dev_workstations_enabled</c></summary>
    public static OrgFeature DevWorkstationsEnabled { get; } = new("dev_workstations_enabled");

    /// <summary><c>source_control_enabled</c></summary>
    public static OrgFeature SourceControlEnabled { get; } = new("source_control_enabled");

    /// <summary><c>ai_gateway_enabled</c></summary>
    public static OrgFeature AiGatewayEnabled { get; } = new("ai_gateway_enabled");

    /// <summary><c>rabbitmq_enabled</c></summary>
    public static OrgFeature RabbitmqEnabled { get; } = new("rabbitmq_enabled");

    /// <summary><c>red_team_enabled</c></summary>
    public static OrgFeature RedTeamEnabled { get; } = new("red_team_enabled");

    /// <summary><c>helm_conversion_enabled</c></summary>
    public static OrgFeature HelmConversionEnabled { get; } = new("helm_conversion_enabled");

    /// <summary><c>sftp_enabled</c></summary>
    public static OrgFeature SftpEnabled { get; } = new("sftp_enabled");

    /// <summary><c>virtual_desktops_enabled</c></summary>
    public static OrgFeature VirtualDesktopsEnabled { get; } = new("virtual_desktops_enabled");

    /// <summary><c>transcription_models_enabled</c></summary>
    public static OrgFeature TranscriptionModelsEnabled { get; } = new("transcription_models_enabled");

    /// <summary><c>argocd_enabled</c></summary>
    public static OrgFeature ArgocdEnabled { get; } = new("argocd_enabled");

    /// <summary><c>yggdrasil_enabled</c></summary>
    public static OrgFeature YggdrasilEnabled { get; } = new("yggdrasil_enabled");

    /// <summary><c>user_pools_enabled</c></summary>
    public static OrgFeature UserPoolsEnabled { get; } = new("user_pools_enabled");

    /// <summary><c>llm_async_enabled</c></summary>
    public static OrgFeature LlmAsyncEnabled { get; } = new("llm_async_enabled");

    /// <summary><c>mcp_gateway_enabled</c></summary>
    public static OrgFeature McpGatewayEnabled { get; } = new("mcp_gateway_enabled");

    /// <summary><c>stream_connect_enabled</c></summary>
    public static OrgFeature StreamConnectEnabled { get; } = new("stream_connect_enabled");

    /// <summary><c>flink_enabled</c></summary>
    public static OrgFeature FlinkEnabled { get; } = new("flink_enabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "airflow_enabled"
                or "sapience_agent_enabled"
                or "sapience_resources_enabled"
                or "ontology_enabled"
                or "alerting_enabled"
                or "model_serving_enabled"
                or "ci_farm_enabled"
                or "kafka_enabled"
                or "scheduled_queries_enabled"
                or "compute_docks_enabled"
                or "model_catalog_enabled"
                or "nextflow_enabled"
                or "virtual_machines_enabled"
                or "decision_models_enabled"
                or "object_storage_enabled"
                or "sql_engine_enabled"
                or "tiny_query_enabled"
                or "dashboards_enabled"
                or "pipelines_enabled"
                or "container_apps_enabled"
                or "registry_enabled"
                or "managed_postgresql_enabled"
                or "kv_cache_enabled"
                or "dev_workstations_enabled"
                or "source_control_enabled"
                or "ai_gateway_enabled"
                or "rabbitmq_enabled"
                or "red_team_enabled"
                or "helm_conversion_enabled"
                or "sftp_enabled"
                or "virtual_desktops_enabled"
                or "transcription_models_enabled"
                or "argocd_enabled"
                or "yggdrasil_enabled"
                or "user_pools_enabled"
                or "llm_async_enabled"
                or "mcp_gateway_enabled"
                or "stream_connect_enabled"
                or "flink_enabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>airflow_enabled</c></summary>
        public const string AirflowEnabled = "airflow_enabled";

        /// <summary><c>sapience_agent_enabled</c></summary>
        public const string SapienceAgentEnabled = "sapience_agent_enabled";

        /// <summary><c>sapience_resources_enabled</c></summary>
        public const string SapienceResourcesEnabled = "sapience_resources_enabled";

        /// <summary><c>ontology_enabled</c></summary>
        public const string OntologyEnabled = "ontology_enabled";

        /// <summary><c>alerting_enabled</c></summary>
        public const string AlertingEnabled = "alerting_enabled";

        /// <summary><c>model_serving_enabled</c></summary>
        public const string ModelServingEnabled = "model_serving_enabled";

        /// <summary><c>ci_farm_enabled</c></summary>
        public const string CiFarmEnabled = "ci_farm_enabled";

        /// <summary><c>kafka_enabled</c></summary>
        public const string KafkaEnabled = "kafka_enabled";

        /// <summary><c>scheduled_queries_enabled</c></summary>
        public const string ScheduledQueriesEnabled = "scheduled_queries_enabled";

        /// <summary><c>compute_docks_enabled</c></summary>
        public const string ComputeDocksEnabled = "compute_docks_enabled";

        /// <summary><c>model_catalog_enabled</c></summary>
        public const string ModelCatalogEnabled = "model_catalog_enabled";

        /// <summary><c>nextflow_enabled</c></summary>
        public const string NextflowEnabled = "nextflow_enabled";

        /// <summary><c>virtual_machines_enabled</c></summary>
        public const string VirtualMachinesEnabled = "virtual_machines_enabled";

        /// <summary><c>decision_models_enabled</c></summary>
        public const string DecisionModelsEnabled = "decision_models_enabled";

        /// <summary><c>object_storage_enabled</c></summary>
        public const string ObjectStorageEnabled = "object_storage_enabled";

        /// <summary><c>sql_engine_enabled</c></summary>
        public const string SqlEngineEnabled = "sql_engine_enabled";

        /// <summary><c>tiny_query_enabled</c></summary>
        public const string TinyQueryEnabled = "tiny_query_enabled";

        /// <summary><c>dashboards_enabled</c></summary>
        public const string DashboardsEnabled = "dashboards_enabled";

        /// <summary><c>pipelines_enabled</c></summary>
        public const string PipelinesEnabled = "pipelines_enabled";

        /// <summary><c>container_apps_enabled</c></summary>
        public const string ContainerAppsEnabled = "container_apps_enabled";

        /// <summary><c>registry_enabled</c></summary>
        public const string RegistryEnabled = "registry_enabled";

        /// <summary><c>managed_postgresql_enabled</c></summary>
        public const string ManagedPostgresqlEnabled = "managed_postgresql_enabled";

        /// <summary><c>kv_cache_enabled</c></summary>
        public const string KvCacheEnabled = "kv_cache_enabled";

        /// <summary><c>dev_workstations_enabled</c></summary>
        public const string DevWorkstationsEnabled = "dev_workstations_enabled";

        /// <summary><c>source_control_enabled</c></summary>
        public const string SourceControlEnabled = "source_control_enabled";

        /// <summary><c>ai_gateway_enabled</c></summary>
        public const string AiGatewayEnabled = "ai_gateway_enabled";

        /// <summary><c>rabbitmq_enabled</c></summary>
        public const string RabbitmqEnabled = "rabbitmq_enabled";

        /// <summary><c>red_team_enabled</c></summary>
        public const string RedTeamEnabled = "red_team_enabled";

        /// <summary><c>helm_conversion_enabled</c></summary>
        public const string HelmConversionEnabled = "helm_conversion_enabled";

        /// <summary><c>sftp_enabled</c></summary>
        public const string SftpEnabled = "sftp_enabled";

        /// <summary><c>virtual_desktops_enabled</c></summary>
        public const string VirtualDesktopsEnabled = "virtual_desktops_enabled";

        /// <summary><c>transcription_models_enabled</c></summary>
        public const string TranscriptionModelsEnabled = "transcription_models_enabled";

        /// <summary><c>argocd_enabled</c></summary>
        public const string ArgocdEnabled = "argocd_enabled";

        /// <summary><c>yggdrasil_enabled</c></summary>
        public const string YggdrasilEnabled = "yggdrasil_enabled";

        /// <summary><c>user_pools_enabled</c></summary>
        public const string UserPoolsEnabled = "user_pools_enabled";

        /// <summary><c>llm_async_enabled</c></summary>
        public const string LlmAsyncEnabled = "llm_async_enabled";

        /// <summary><c>mcp_gateway_enabled</c></summary>
        public const string McpGatewayEnabled = "mcp_gateway_enabled";

        /// <summary><c>stream_connect_enabled</c></summary>
        public const string StreamConnectEnabled = "stream_connect_enabled";

        /// <summary><c>flink_enabled</c></summary>
        public const string FlinkEnabled = "flink_enabled";
    }

    static OrgFeature IStringEnum<OrgFeature>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator OrgFeature(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
