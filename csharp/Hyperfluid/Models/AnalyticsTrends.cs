// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AnalyticsTrends</c> object.</summary>
public sealed partial record AnalyticsTrends
{
    /// <summary>The <c>granularity</c> property.</summary>
    [JsonPropertyName("granularity")]
    public required string Granularity { get; init; }

    /// <summary>The <c>points</c> property.</summary>
    [JsonPropertyName("points")]
    public required IReadOnlyList<AnalyticsTrendPoint> Points { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AnalyticsTrends? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Granularity, other.Granularity)
        && global::Hyperfluid.Equality.Equal(Points, other.Points)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Granularity));
        hash.Add(global::Hyperfluid.Equality.Hash(Points));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
