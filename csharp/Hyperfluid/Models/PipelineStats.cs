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
/// Aggregated statistics for a pipeline, derived from its run history.
/// </summary>
public sealed partial record PipelineStats
{
    /// <summary>The <c>completed_runs</c> property.</summary>
    [JsonPropertyName("completed_runs")]
    public required long CompletedRuns { get; init; }

    /// <summary>The <c>failed_runs</c> property.</summary>
    [JsonPropertyName("failed_runs")]
    public required long FailedRuns { get; init; }

    /// <summary>The <c>last_run_at</c> property.</summary>
    [JsonPropertyName("last_run_at")]
    public string? LastRunAt { get; init; }

    /// <summary>The <c>total_failures</c> property.</summary>
    [JsonPropertyName("total_failures")]
    public required long TotalFailures { get; init; }

    /// <summary>The <c>total_runs</c> property.</summary>
    [JsonPropertyName("total_runs")]
    public required long TotalRuns { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineStats? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CompletedRuns, other.CompletedRuns)
        && global::Hyperfluid.Equality.Equal(FailedRuns, other.FailedRuns)
        && global::Hyperfluid.Equality.Equal(LastRunAt, other.LastRunAt)
        && global::Hyperfluid.Equality.Equal(TotalFailures, other.TotalFailures)
        && global::Hyperfluid.Equality.Equal(TotalRuns, other.TotalRuns)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedRuns));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedRuns));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalFailures));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalRuns));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
