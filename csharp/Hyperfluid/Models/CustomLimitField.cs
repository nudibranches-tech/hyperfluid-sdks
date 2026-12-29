// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CustomLimitField>))]
public readonly partial record struct CustomLimitField(string Value) : IStringEnum<CustomLimitField>
{
    /// <summary><c>max_harbors</c></summary>
    public static CustomLimitField MaxHarbors { get; } = new("max_harbors");

    /// <summary><c>max_data_docks</c></summary>
    public static CustomLimitField MaxDataDocks { get; } = new("max_data_docks");

    /// <summary><c>max_pipelines</c></summary>
    public static CustomLimitField MaxPipelines { get; } = new("max_pipelines");

    /// <summary><c>max_model_servings</c></summary>
    public static CustomLimitField MaxModelServings { get; } = new("max_model_servings");

    /// <summary><c>max_users</c></summary>
    public static CustomLimitField MaxUsers { get; } = new("max_users");

    /// <summary><c>max_api_keys</c></summary>
    public static CustomLimitField MaxApiKeys { get; } = new("max_api_keys");

    /// <summary><c>max_service_accounts</c></summary>
    public static CustomLimitField MaxServiceAccounts { get; } = new("max_service_accounts");

    /// <summary><c>max_kafka_services</c></summary>
    public static CustomLimitField MaxKafkaServices { get; } = new("max_kafka_services");

    /// <summary><c>max_kafka_clients</c></summary>
    public static CustomLimitField MaxKafkaClients { get; } = new("max_kafka_clients");

    /// <summary><c>max_stream_connectors</c></summary>
    public static CustomLimitField MaxStreamConnectors { get; } = new("max_stream_connectors");

    /// <summary><c>max_kafka_replications</c></summary>
    public static CustomLimitField MaxKafkaReplications { get; } = new("max_kafka_replications");

    /// <summary><c>max_flink_deployments</c></summary>
    public static CustomLimitField MaxFlinkDeployments { get; } = new("max_flink_deployments");

    /// <summary><c>max_kafka_gateway_ports</c></summary>
    public static CustomLimitField MaxKafkaGatewayPorts { get; } = new("max_kafka_gateway_ports");

    /// <summary><c>max_nextflow_environments</c></summary>
    public static CustomLimitField MaxNextflowEnvironments { get; } = new("max_nextflow_environments");

    /// <summary><c>max_storage_gb</c></summary>
    public static CustomLimitField MaxStorageGb { get; } = new("max_storage_gb");

    /// <summary><c>max_vcpu</c></summary>
    public static CustomLimitField MaxVcpu { get; } = new("max_vcpu");

    /// <summary><c>max_ram_gb</c></summary>
    public static CustomLimitField MaxRamGb { get; } = new("max_ram_gb");

    /// <summary><c>max_gpus</c></summary>
    public static CustomLimitField MaxGpus { get; } = new("max_gpus");

    /// <summary><c>max_pipeline_runs_monthly</c></summary>
    public static CustomLimitField MaxPipelineRunsMonthly { get; } = new("max_pipeline_runs_monthly");

    /// <summary><c>max_llm_tokens_monthly</c></summary>
    public static CustomLimitField MaxLlmTokensMonthly { get; } = new("max_llm_tokens_monthly");

    /// <summary><c>max_llm_tokens_per_slot</c></summary>
    public static CustomLimitField MaxLlmTokensPerSlot { get; } = new("max_llm_tokens_per_slot");

    /// <summary><c>max_llm_rpm</c></summary>
    public static CustomLimitField MaxLlmRpm { get; } = new("max_llm_rpm");

    /// <summary><c>max_llm_tpm</c></summary>
    public static CustomLimitField MaxLlmTpm { get; } = new("max_llm_tpm");

    /// <summary><c>max_api_calls_daily</c></summary>
    public static CustomLimitField MaxApiCallsDaily { get; } = new("max_api_calls_daily");

    /// <summary><c>max_red_team_runs_monthly</c></summary>
    public static CustomLimitField MaxRedTeamRunsMonthly { get; } = new("max_red_team_runs_monthly");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "max_harbors"
                or "max_data_docks"
                or "max_pipelines"
                or "max_model_servings"
                or "max_users"
                or "max_api_keys"
                or "max_service_accounts"
                or "max_kafka_services"
                or "max_kafka_clients"
                or "max_stream_connectors"
                or "max_kafka_replications"
                or "max_flink_deployments"
                or "max_kafka_gateway_ports"
                or "max_nextflow_environments"
                or "max_storage_gb"
                or "max_vcpu"
                or "max_ram_gb"
                or "max_gpus"
                or "max_pipeline_runs_monthly"
                or "max_llm_tokens_monthly"
                or "max_llm_tokens_per_slot"
                or "max_llm_rpm"
                or "max_llm_tpm"
                or "max_api_calls_daily"
                or "max_red_team_runs_monthly";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>max_harbors</c></summary>
        public const string MaxHarbors = "max_harbors";

        /// <summary><c>max_data_docks</c></summary>
        public const string MaxDataDocks = "max_data_docks";

        /// <summary><c>max_pipelines</c></summary>
        public const string MaxPipelines = "max_pipelines";

        /// <summary><c>max_model_servings</c></summary>
        public const string MaxModelServings = "max_model_servings";

        /// <summary><c>max_users</c></summary>
        public const string MaxUsers = "max_users";

        /// <summary><c>max_api_keys</c></summary>
        public const string MaxApiKeys = "max_api_keys";

        /// <summary><c>max_service_accounts</c></summary>
        public const string MaxServiceAccounts = "max_service_accounts";

        /// <summary><c>max_kafka_services</c></summary>
        public const string MaxKafkaServices = "max_kafka_services";

        /// <summary><c>max_kafka_clients</c></summary>
        public const string MaxKafkaClients = "max_kafka_clients";

        /// <summary><c>max_stream_connectors</c></summary>
        public const string MaxStreamConnectors = "max_stream_connectors";

        /// <summary><c>max_kafka_replications</c></summary>
        public const string MaxKafkaReplications = "max_kafka_replications";

        /// <summary><c>max_flink_deployments</c></summary>
        public const string MaxFlinkDeployments = "max_flink_deployments";

        /// <summary><c>max_kafka_gateway_ports</c></summary>
        public const string MaxKafkaGatewayPorts = "max_kafka_gateway_ports";

        /// <summary><c>max_nextflow_environments</c></summary>
        public const string MaxNextflowEnvironments = "max_nextflow_environments";

        /// <summary><c>max_storage_gb</c></summary>
        public const string MaxStorageGb = "max_storage_gb";

        /// <summary><c>max_vcpu</c></summary>
        public const string MaxVcpu = "max_vcpu";

        /// <summary><c>max_ram_gb</c></summary>
        public const string MaxRamGb = "max_ram_gb";

        /// <summary><c>max_gpus</c></summary>
        public const string MaxGpus = "max_gpus";

        /// <summary><c>max_pipeline_runs_monthly</c></summary>
        public const string MaxPipelineRunsMonthly = "max_pipeline_runs_monthly";

        /// <summary><c>max_llm_tokens_monthly</c></summary>
        public const string MaxLlmTokensMonthly = "max_llm_tokens_monthly";

        /// <summary><c>max_llm_tokens_per_slot</c></summary>
        public const string MaxLlmTokensPerSlot = "max_llm_tokens_per_slot";

        /// <summary><c>max_llm_rpm</c></summary>
        public const string MaxLlmRpm = "max_llm_rpm";

        /// <summary><c>max_llm_tpm</c></summary>
        public const string MaxLlmTpm = "max_llm_tpm";

        /// <summary><c>max_api_calls_daily</c></summary>
        public const string MaxApiCallsDaily = "max_api_calls_daily";

        /// <summary><c>max_red_team_runs_monthly</c></summary>
        public const string MaxRedTeamRunsMonthly = "max_red_team_runs_monthly";
    }

    static CustomLimitField IStringEnum<CustomLimitField>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CustomLimitField(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
