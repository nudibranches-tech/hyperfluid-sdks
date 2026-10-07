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
/// The live <c>Dagster</c> CRD spec (source of truth in K8s), including fields the DB
/// does not cache (sleep_mode).
/// </summary>
public sealed partial record DagsterCrdSpecResponse
{
    /// <summary>The <c>code_location_image</c> property.</summary>
    [JsonPropertyName("code_location_image")]
    public string? CodeLocationImage { get; init; }

    /// <summary>The <c>compute_log_bucket</c> property.</summary>
    [JsonPropertyName("compute_log_bucket")]
    public string? ComputeLogBucket { get; init; }

    /// <summary>The <c>cpu_limit</c> property.</summary>
    [JsonPropertyName("cpu_limit")]
    public string? CpuLimit { get; init; }

    /// <summary>The <c>cpu_request</c> property.</summary>
    [JsonPropertyName("cpu_request")]
    public string? CpuRequest { get; init; }

    /// <summary>The <c>memory_limit</c> property.</summary>
    [JsonPropertyName("memory_limit")]
    public string? MemoryLimit { get; init; }

    /// <summary>The <c>memory_request</c> property.</summary>
    [JsonPropertyName("memory_request")]
    public string? MemoryRequest { get; init; }

    /// <summary>The <c>postgres_ref</c> property.</summary>
    [JsonPropertyName("postgres_ref")]
    public string? PostgresRef { get; init; }

    /// <summary>The <c>sleep_mode</c> property.</summary>
    [JsonPropertyName("sleep_mode")]
    public required bool SleepMode { get; init; }

    /// <summary>The <c>webserver_replicas</c> property.</summary>
    [JsonPropertyName("webserver_replicas")]
    public required int WebserverReplicas { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DagsterCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CodeLocationImage, other.CodeLocationImage)
        && global::Hyperfluid.Equality.Equal(ComputeLogBucket, other.ComputeLogBucket)
        && global::Hyperfluid.Equality.Equal(CpuLimit, other.CpuLimit)
        && global::Hyperfluid.Equality.Equal(CpuRequest, other.CpuRequest)
        && global::Hyperfluid.Equality.Equal(MemoryLimit, other.MemoryLimit)
        && global::Hyperfluid.Equality.Equal(MemoryRequest, other.MemoryRequest)
        && global::Hyperfluid.Equality.Equal(PostgresRef, other.PostgresRef)
        && global::Hyperfluid.Equality.Equal(SleepMode, other.SleepMode)
        && global::Hyperfluid.Equality.Equal(WebserverReplicas, other.WebserverReplicas)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CodeLocationImage));
        hash.Add(global::Hyperfluid.Equality.Hash(ComputeLogBucket));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(PostgresRef));
        hash.Add(global::Hyperfluid.Equality.Hash(SleepMode));
        hash.Add(global::Hyperfluid.Equality.Hash(WebserverReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
