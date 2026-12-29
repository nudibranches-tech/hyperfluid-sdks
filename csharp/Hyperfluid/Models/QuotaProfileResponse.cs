// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>QuotaProfileResponse</c> object.</summary>
public sealed partial record QuotaProfileResponse
{
    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The plan organizations created without one are placed on.
    /// </summary>
    [JsonPropertyName("is_default")]
    public required bool IsDefault { get; init; }

    /// <summary>
    /// Service class given to an org a model's policy does not list
    /// (<c>reserved</c> | <c>high</c> | <c>standard</c> | <c>best_effort</c>).
    /// </summary>
    [JsonPropertyName("llm_default_class")]
    public string? LlmDefaultClass { get; init; }

    /// <summary>
    /// Whether the org may use off-peak-only keys and earn the discount.
    /// </summary>
    [JsonPropertyName("llm_offpeak_eligible")]
    public bool? LlmOffpeakEligible { get; init; }

    /// <summary>The <c>max_api_calls_daily</c> property.</summary>
    [JsonPropertyName("max_api_calls_daily")]
    public required long MaxApiCallsDaily { get; init; }

    /// <summary>The <c>max_api_keys</c> property.</summary>
    [JsonPropertyName("max_api_keys")]
    public required int MaxApiKeys { get; init; }

    /// <summary>The <c>max_data_docks</c> property.</summary>
    [JsonPropertyName("max_data_docks")]
    public required int MaxDataDocks { get; init; }

    /// <summary>The <c>max_flink_deployments</c> property.</summary>
    [JsonPropertyName("max_flink_deployments")]
    public required int MaxFlinkDeployments { get; init; }

    /// <summary>
    /// GPUs the org may hold at once, across every workload kind.
    /// </summary>
    [JsonPropertyName("max_gpus")]
    public required int MaxGpus { get; init; }

    /// <summary>The <c>max_harbors</c> property.</summary>
    [JsonPropertyName("max_harbors")]
    public required int MaxHarbors { get; init; }

    /// <summary>The <c>max_kafka_clients</c> property.</summary>
    [JsonPropertyName("max_kafka_clients")]
    public required int MaxKafkaClients { get; init; }

    /// <summary>The <c>max_kafka_gateway_ports</c> property.</summary>
    [JsonPropertyName("max_kafka_gateway_ports")]
    public required int MaxKafkaGatewayPorts { get; init; }

    /// <summary>The <c>max_kafka_replications</c> property.</summary>
    [JsonPropertyName("max_kafka_replications")]
    public required int MaxKafkaReplications { get; init; }

    /// <summary>The <c>max_kafka_services</c> property.</summary>
    [JsonPropertyName("max_kafka_services")]
    public required int MaxKafkaServices { get; init; }

    /// <summary>
    /// Inference requests per minute allowed through the LLM gateway. <c>-1</c> = unlimited, in which case the platform's
    /// <c>InferencePolicy</c> defaults apply instead.
    /// </summary>
    [JsonPropertyName("max_llm_rpm")]
    public required int MaxLlmRpm { get; init; }

    /// <summary>The <c>max_llm_tokens_monthly</c> property.</summary>
    [JsonPropertyName("max_llm_tokens_monthly")]
    public required long MaxLlmTokensMonthly { get; init; }

    /// <summary>
    /// Counted tokens per 2h slot. <c>-1</c> = unlimited. Optional in the
    /// schema so a client generated from this spec still reads a console that
    /// predates the field.
    /// </summary>
    [JsonPropertyName("max_llm_tokens_per_slot")]
    public long? MaxLlmTokensPerSlot { get; init; }

    /// <summary>
    /// Inference tokens per minute, same contract as <c>max_llm_rpm</c>.
    /// </summary>
    [JsonPropertyName("max_llm_tpm")]
    public required long MaxLlmTpm { get; init; }

    /// <summary>The <c>max_model_servings</c> property.</summary>
    [JsonPropertyName("max_model_servings")]
    public required int MaxModelServings { get; init; }

    /// <summary>The <c>max_nextflow_environments</c> property.</summary>
    [JsonPropertyName("max_nextflow_environments")]
    public required int MaxNextflowEnvironments { get; init; }

    /// <summary>The <c>max_pipeline_runs_monthly</c> property.</summary>
    [JsonPropertyName("max_pipeline_runs_monthly")]
    public required int MaxPipelineRunsMonthly { get; init; }

    /// <summary>The <c>max_pipelines</c> property.</summary>
    [JsonPropertyName("max_pipelines")]
    public required int MaxPipelines { get; init; }

    /// <summary>The <c>max_ram_gb</c> property.</summary>
    [JsonPropertyName("max_ram_gb")]
    public required int MaxRamGb { get; init; }

    /// <summary>The <c>max_red_team_runs_monthly</c> property.</summary>
    [JsonPropertyName("max_red_team_runs_monthly")]
    public required int MaxRedTeamRunsMonthly { get; init; }

    /// <summary>The <c>max_service_accounts</c> property.</summary>
    [JsonPropertyName("max_service_accounts")]
    public required int MaxServiceAccounts { get; init; }

    /// <summary>The <c>max_storage_gb</c> property.</summary>
    [JsonPropertyName("max_storage_gb")]
    public required int MaxStorageGb { get; init; }

    /// <summary>The <c>max_stream_connectors</c> property.</summary>
    [JsonPropertyName("max_stream_connectors")]
    public required int MaxStreamConnectors { get; init; }

    /// <summary>The <c>max_users</c> property.</summary>
    [JsonPropertyName("max_users")]
    public required int MaxUsers { get; init; }

    /// <summary>The <c>max_vcpu</c> property.</summary>
    [JsonPropertyName("max_vcpu")]
    public required int MaxVcpu { get; init; }

    /// <summary>The <c>max_virtual_machines</c> property.</summary>
    [JsonPropertyName("max_virtual_machines")]
    public required int MaxVirtualMachines { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>storage_limits</c> property.</summary>
    [JsonPropertyName("storage_limits")]
    public StorageLimits? StorageLimits { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(QuotaProfileResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsDefault, other.IsDefault)
        && global::Hyperfluid.Equality.Equal(LlmDefaultClass, other.LlmDefaultClass)
        && global::Hyperfluid.Equality.Equal(LlmOffpeakEligible, other.LlmOffpeakEligible)
        && global::Hyperfluid.Equality.Equal(MaxApiCallsDaily, other.MaxApiCallsDaily)
        && global::Hyperfluid.Equality.Equal(MaxApiKeys, other.MaxApiKeys)
        && global::Hyperfluid.Equality.Equal(MaxDataDocks, other.MaxDataDocks)
        && global::Hyperfluid.Equality.Equal(MaxFlinkDeployments, other.MaxFlinkDeployments)
        && global::Hyperfluid.Equality.Equal(MaxGpus, other.MaxGpus)
        && global::Hyperfluid.Equality.Equal(MaxHarbors, other.MaxHarbors)
        && global::Hyperfluid.Equality.Equal(MaxKafkaClients, other.MaxKafkaClients)
        && global::Hyperfluid.Equality.Equal(MaxKafkaGatewayPorts, other.MaxKafkaGatewayPorts)
        && global::Hyperfluid.Equality.Equal(MaxKafkaReplications, other.MaxKafkaReplications)
        && global::Hyperfluid.Equality.Equal(MaxKafkaServices, other.MaxKafkaServices)
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTokensMonthly, other.MaxLlmTokensMonthly)
        && global::Hyperfluid.Equality.Equal(MaxLlmTokensPerSlot, other.MaxLlmTokensPerSlot)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(MaxModelServings, other.MaxModelServings)
        && global::Hyperfluid.Equality.Equal(MaxNextflowEnvironments, other.MaxNextflowEnvironments)
        && global::Hyperfluid.Equality.Equal(MaxPipelineRunsMonthly, other.MaxPipelineRunsMonthly)
        && global::Hyperfluid.Equality.Equal(MaxPipelines, other.MaxPipelines)
        && global::Hyperfluid.Equality.Equal(MaxRamGb, other.MaxRamGb)
        && global::Hyperfluid.Equality.Equal(MaxRedTeamRunsMonthly, other.MaxRedTeamRunsMonthly)
        && global::Hyperfluid.Equality.Equal(MaxServiceAccounts, other.MaxServiceAccounts)
        && global::Hyperfluid.Equality.Equal(MaxStorageGb, other.MaxStorageGb)
        && global::Hyperfluid.Equality.Equal(MaxStreamConnectors, other.MaxStreamConnectors)
        && global::Hyperfluid.Equality.Equal(MaxUsers, other.MaxUsers)
        && global::Hyperfluid.Equality.Equal(MaxVcpu, other.MaxVcpu)
        && global::Hyperfluid.Equality.Equal(MaxVirtualMachines, other.MaxVirtualMachines)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(StorageLimits, other.StorageLimits)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(LlmDefaultClass));
        hash.Add(global::Hyperfluid.Equality.Hash(LlmOffpeakEligible));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxApiCallsDaily));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxApiKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDataDocks));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxFlinkDeployments));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxGpus));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxHarbors));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxKafkaClients));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxKafkaGatewayPorts));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxKafkaReplications));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxKafkaServices));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTokensMonthly));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTokensPerSlot));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxModelServings));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxNextflowEnvironments));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxPipelineRunsMonthly));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxPipelines));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxRamGb));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxRedTeamRunsMonthly));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxServiceAccounts));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxStorageGb));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxStreamConnectors));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxUsers));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxVcpu));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxVirtualMachines));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageLimits));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
