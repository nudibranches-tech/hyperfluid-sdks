// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BifrostOverviewResponse</c> object.</summary>
public sealed partial record BifrostOverviewResponse
{
    /// <summary>The <c>distinct_principals</c> property.</summary>
    [JsonPropertyName("distinct_principals")]
    public required long DistinctPrincipals { get; init; }

    /// <summary>The <c>distinct_tables</c> property.</summary>
    [JsonPropertyName("distinct_tables")]
    public required long DistinctTables { get; init; }

    /// <summary>The <c>end</c> property.</summary>
    [JsonPropertyName("end")]
    public required long End { get; init; }

    /// <summary>The <c>error_rate</c> property.</summary>
    [JsonPropertyName("error_rate")]
    public required double ErrorRate { get; init; }

    /// <summary>The <c>p50_duration_ms</c> property.</summary>
    [JsonPropertyName("p50_duration_ms")]
    public double? P50DurationMs { get; init; }

    /// <summary>The <c>p95_duration_ms</c> property.</summary>
    [JsonPropertyName("p95_duration_ms")]
    public double? P95DurationMs { get; init; }

    /// <summary>The <c>p99_duration_ms</c> property.</summary>
    [JsonPropertyName("p99_duration_ms")]
    public double? P99DurationMs { get; init; }

    /// <summary>
    /// The preset read (<c>1h</c>…), or <c>custom</c> for an explicit <c>from</c>/<c>to</c>.
    /// </summary>
    [JsonPropertyName("range")]
    public required string Range { get; init; }

    /// <summary>The <c>start</c> property.</summary>
    [JsonPropertyName("start")]
    public required long Start { get; init; }

    /// <summary>
    /// <c>None</c> under the same empty-window rule as <c>total_rows</c>; also honestly
    /// PARTIAL by construction — <c>bytes_scanned</c> is Trino-only (ADR-0022:
    /// null on graphql/fts/vector paths), so a non-<c>None</c> value still
    /// undercounts non-Trino consumption.
    /// </summary>
    [JsonPropertyName("total_bytes")]
    public long? TotalBytes { get; init; }

    /// <summary>The <c>total_queries</c> property.</summary>
    [JsonPropertyName("total_queries")]
    public required long TotalQueries { get; init; }

    /// <summary>
    /// <c>None</c> when the window has zero matching events.
    /// </summary>
    [JsonPropertyName("total_rows")]
    public long? TotalRows { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BifrostOverviewResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DistinctPrincipals, other.DistinctPrincipals)
        && global::Hyperfluid.Equality.Equal(DistinctTables, other.DistinctTables)
        && global::Hyperfluid.Equality.Equal(End, other.End)
        && global::Hyperfluid.Equality.Equal(ErrorRate, other.ErrorRate)
        && global::Hyperfluid.Equality.Equal(P50DurationMs, other.P50DurationMs)
        && global::Hyperfluid.Equality.Equal(P95DurationMs, other.P95DurationMs)
        && global::Hyperfluid.Equality.Equal(P99DurationMs, other.P99DurationMs)
        && global::Hyperfluid.Equality.Equal(Range, other.Range)
        && global::Hyperfluid.Equality.Equal(Start, other.Start)
        && global::Hyperfluid.Equality.Equal(TotalBytes, other.TotalBytes)
        && global::Hyperfluid.Equality.Equal(TotalQueries, other.TotalQueries)
        && global::Hyperfluid.Equality.Equal(TotalRows, other.TotalRows)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DistinctPrincipals));
        hash.Add(global::Hyperfluid.Equality.Hash(DistinctTables));
        hash.Add(global::Hyperfluid.Equality.Hash(End));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorRate));
        hash.Add(global::Hyperfluid.Equality.Hash(P50DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(P95DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(P99DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Range));
        hash.Add(global::Hyperfluid.Equality.Hash(Start));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalQueries));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalRows));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
