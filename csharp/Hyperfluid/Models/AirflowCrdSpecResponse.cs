// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The live <c>Airflow</c> CRD spec (source of truth in K8s), including fields the
/// DB does not cache (<c>sleep_mode</c>, the raw <c>dag_source</c> reference, egress,
/// config overrides, task quota) plus the operator-owned <c>status</c>.
/// </summary>
public sealed partial record AirflowCrdSpecResponse
{
    /// <summary>
    /// <c>airflow.cfg</c> overrides (<c>section.key</c> → value); <c>None</c> = none set.
    /// </summary>
    [JsonPropertyName("config")]
    public IReadOnlyDictionary<string, string>? Config { get; init; }

    /// <summary>The <c>cpu_limit</c> property.</summary>
    [JsonPropertyName("cpu_limit")]
    public string? CpuLimit { get; init; }

    /// <summary>The <c>cpu_request</c> property.</summary>
    [JsonPropertyName("cpu_request")]
    public string? CpuRequest { get; init; }

    /// <summary>
    /// User-supplied bucket reference from <c>dag_source</c>, if any. <c>None</c> means
    /// either "not yet resolved" or "controller-provisioned" — the resolved
    /// name is available on the instance's <c>dag_bucket</c> (DB-cached status).
    /// </summary>
    [JsonPropertyName("dag_bucket_ref")]
    public string? DagBucketRef { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public AirflowEgressRequest? Egress { get; init; }

    /// <summary>
    /// The CR's <c>metadata.generation</c> this spec was read at. Send it back as
    /// <c>egress_generation</c> on an egress <c>PATCH</c> to have it refused with a
    /// <c>409</c> if the spec changed in between (C30).
    /// </summary>
    [JsonPropertyName("generation")]
    public long? Generation { get; init; }

    /// <summary>The <c>memory_limit</c> property.</summary>
    [JsonPropertyName("memory_limit")]
    public string? MemoryLimit { get; init; }

    /// <summary>The <c>memory_request</c> property.</summary>
    [JsonPropertyName("memory_request")]
    public string? MemoryRequest { get; init; }

    /// <summary>The <c>postgres_ref</c> property.</summary>
    [JsonPropertyName("postgres_ref")]
    public string? PostgresRef { get; init; }

    /// <summary>The <c>runtime_image</c> property.</summary>
    [JsonPropertyName("runtime_image")]
    public string? RuntimeImage { get; init; }

    /// <summary>The <c>sleep_mode</c> property.</summary>
    [JsonPropertyName("sleep_mode")]
    public required bool SleepMode { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required AirflowCrdStatusResponse Status { get; init; }

    /// <summary>
    /// <c>count/pods</c> ceiling of the task namespace; <c>None</c> = platform default.
    /// </summary>
    [JsonPropertyName("task_quota_max_pods")]
    public int? TaskQuotaMaxPods { get; init; }

    /// <summary>The <c>triggerer_enabled</c> property.</summary>
    [JsonPropertyName("triggerer_enabled")]
    public required bool TriggererEnabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(CpuLimit, other.CpuLimit)
        && global::Hyperfluid.Equality.Equal(CpuRequest, other.CpuRequest)
        && global::Hyperfluid.Equality.Equal(DagBucketRef, other.DagBucketRef)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Generation, other.Generation)
        && global::Hyperfluid.Equality.Equal(MemoryLimit, other.MemoryLimit)
        && global::Hyperfluid.Equality.Equal(MemoryRequest, other.MemoryRequest)
        && global::Hyperfluid.Equality.Equal(PostgresRef, other.PostgresRef)
        && global::Hyperfluid.Equality.Equal(RuntimeImage, other.RuntimeImage)
        && global::Hyperfluid.Equality.Equal(SleepMode, other.SleepMode)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TaskQuotaMaxPods, other.TaskQuotaMaxPods)
        && global::Hyperfluid.Equality.Equal(TriggererEnabled, other.TriggererEnabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(DagBucketRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Generation));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(PostgresRef));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(SleepMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskQuotaMaxPods));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggererEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
