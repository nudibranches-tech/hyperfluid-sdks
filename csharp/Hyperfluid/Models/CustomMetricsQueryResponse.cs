// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CustomMetricsQueryResponse</c> object.</summary>
public sealed partial record CustomMetricsQueryResponse
{
    /// <summary>The <c>end</c> property.</summary>
    [JsonPropertyName("end")]
    public required long End { get; init; }

    /// <summary>The <c>range</c> property.</summary>
    [JsonPropertyName("range")]
    public required string Range { get; init; }

    /// <summary>The <c>resource_id</c> property.</summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>series</c> property.</summary>
    [JsonPropertyName("series")]
    public required IReadOnlyList<CustomMetricSeriesDto> Series { get; init; }

    /// <summary>The <c>start</c> property.</summary>
    [JsonPropertyName("start")]
    public required long Start { get; init; }

    /// <summary>The <c>step_seconds</c> property.</summary>
    [JsonPropertyName("step_seconds")]
    public required long StepSeconds { get; init; }

    /// <summary>
    /// <c>true</c> when more series matched than the cap and the rest were dropped:
    /// aggregate (<c>sum by (…)</c>) to see them all.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CustomMetricsQueryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(End, other.End)
        && global::Hyperfluid.Equality.Equal(Range, other.Range)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Series, other.Series)
        && global::Hyperfluid.Equality.Equal(Start, other.Start)
        && global::Hyperfluid.Equality.Equal(StepSeconds, other.StepSeconds)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(End));
        hash.Add(global::Hyperfluid.Equality.Hash(Range));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Series));
        hash.Add(global::Hyperfluid.Equality.Hash(Start));
        hash.Add(global::Hyperfluid.Equality.Hash(StepSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
