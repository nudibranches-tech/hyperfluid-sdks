// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AnalyticsTrendPoint</c> object.</summary>
public sealed partial record AnalyticsTrendPoint
{
    /// <summary>The <c>avg_execution_time_ms</c> property.</summary>
    [JsonPropertyName("avg_execution_time_ms")]
    public double? AvgExecutionTimeMs { get; init; }

    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public required DateTimeOffset Bucket { get; init; }

    /// <summary>The <c>failed_count</c> property.</summary>
    [JsonPropertyName("failed_count")]
    public required long FailedCount { get; init; }

    /// <summary>The <c>query_count</c> property.</summary>
    [JsonPropertyName("query_count")]
    public required long QueryCount { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AnalyticsTrendPoint? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AvgExecutionTimeMs, other.AvgExecutionTimeMs)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(FailedCount, other.FailedCount)
        && global::Hyperfluid.Equality.Equal(QueryCount, other.QueryCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AvgExecutionTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
