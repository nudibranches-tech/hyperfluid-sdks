// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AnalyticsSummary</c> object.</summary>
public sealed partial record AnalyticsSummary
{
    /// <summary>The <c>avg_execution_time_ms</c> property.</summary>
    [JsonPropertyName("avg_execution_time_ms")]
    public double? AvgExecutionTimeMs { get; init; }

    /// <summary>The <c>avg_peak_memory_bytes</c> property.</summary>
    [JsonPropertyName("avg_peak_memory_bytes")]
    public double? AvgPeakMemoryBytes { get; init; }

    /// <summary>The <c>failed_queries</c> property.</summary>
    [JsonPropertyName("failed_queries")]
    public required long FailedQueries { get; init; }

    /// <summary>The <c>p95_execution_time_ms</c> property.</summary>
    [JsonPropertyName("p95_execution_time_ms")]
    public double? P95ExecutionTimeMs { get; init; }

    /// <summary>The <c>success_rate</c> property.</summary>
    [JsonPropertyName("success_rate")]
    public required double SuccessRate { get; init; }

    /// <summary>The <c>successful_queries</c> property.</summary>
    [JsonPropertyName("successful_queries")]
    public required long SuccessfulQueries { get; init; }

    /// <summary>The <c>total_bytes_scanned</c> property.</summary>
    [JsonPropertyName("total_bytes_scanned")]
    public long? TotalBytesScanned { get; init; }

    /// <summary>The <c>total_queries</c> property.</summary>
    [JsonPropertyName("total_queries")]
    public required long TotalQueries { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AnalyticsSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AvgExecutionTimeMs, other.AvgExecutionTimeMs)
        && global::Hyperfluid.Equality.Equal(AvgPeakMemoryBytes, other.AvgPeakMemoryBytes)
        && global::Hyperfluid.Equality.Equal(FailedQueries, other.FailedQueries)
        && global::Hyperfluid.Equality.Equal(P95ExecutionTimeMs, other.P95ExecutionTimeMs)
        && global::Hyperfluid.Equality.Equal(SuccessRate, other.SuccessRate)
        && global::Hyperfluid.Equality.Equal(SuccessfulQueries, other.SuccessfulQueries)
        && global::Hyperfluid.Equality.Equal(TotalBytesScanned, other.TotalBytesScanned)
        && global::Hyperfluid.Equality.Equal(TotalQueries, other.TotalQueries)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AvgExecutionTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(AvgPeakMemoryBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedQueries));
        hash.Add(global::Hyperfluid.Equality.Hash(P95ExecutionTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(SuccessRate));
        hash.Add(global::Hyperfluid.Equality.Hash(SuccessfulQueries));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalBytesScanned));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalQueries));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
