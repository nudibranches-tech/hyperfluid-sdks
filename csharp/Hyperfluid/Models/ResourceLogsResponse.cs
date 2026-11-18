// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ResourceLogsResponse</c> object.</summary>
public sealed partial record ResourceLogsResponse
{
    /// <summary>The <c>end</c> property.</summary>
    [JsonPropertyName("end")]
    public required long End { get; init; }

    /// <summary>
    /// Log entries, newest first.
    /// </summary>
    [JsonPropertyName("entries")]
    public required IReadOnlyList<LogEntryDto> Entries { get; init; }

    /// <summary>
    /// Volume-over-time histogram buckets, ascending by time — for the bar
    /// chart above the entries. Reflects the active search/level/pod/container
    /// filters and the query window. Best-effort: empty when the facet query
    /// returned nothing or failed.
    /// </summary>
    [JsonPropertyName("histogram")]
    public required IReadOnlyList<HistogramBucketDto> Histogram { get; init; }

    /// <summary>
    /// Effective (clamped) entry cap applied to this query.
    /// </summary>
    [JsonPropertyName("limit")]
    public required int Limit { get; init; }

    /// <summary>The <c>parts</c> property.</summary>
    [JsonPropertyName("parts")]
    public LogsPartsDto? Parts { get; init; }

    /// <summary>The <c>range</c> property.</summary>
    [JsonPropertyName("range")]
    public required MetricsRange Range { get; init; }

    /// <summary>The <c>resource_id</c> property.</summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public required string ResourceType { get; init; }

    /// <summary>
    /// Distinct (pod, container) sources present in scope, most active first —
    /// for the UI source filter. Best-effort: empty when the facet query
    /// returned nothing or failed.
    /// </summary>
    [JsonPropertyName("sources")]
    public required IReadOnlyList<LogSourceDto> Sources { get; init; }

    /// <summary>The <c>start</c> property.</summary>
    [JsonPropertyName("start")]
    public required long Start { get; init; }

    /// <summary>
    /// True when the backend returned <c>limit</c> entries — older matching
    /// entries likely exist beyond the cap.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceLogsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(End, other.End)
        && global::Hyperfluid.Equality.Equal(Entries, other.Entries)
        && global::Hyperfluid.Equality.Equal(Histogram, other.Histogram)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(Range, other.Range)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(Sources, other.Sources)
        && global::Hyperfluid.Equality.Equal(Start, other.Start)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(End));
        hash.Add(global::Hyperfluid.Equality.Hash(Entries));
        hash.Add(global::Hyperfluid.Equality.Hash(Histogram));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(Range));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(Sources));
        hash.Add(global::Hyperfluid.Equality.Hash(Start));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
