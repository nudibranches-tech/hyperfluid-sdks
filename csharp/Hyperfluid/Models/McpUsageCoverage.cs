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
/// The part of the period the numbers stand for. Outside of it nothing is known:
/// show no zero there.
/// </summary>
public sealed partial record McpUsageCoverage
{
    /// <summary>The <c>counted_from</c> property.</summary>
    [JsonPropertyName("counted_from")]
    public required DateTimeOffset CountedFrom { get; init; }

    /// <summary>The <c>counted_through</c> property.</summary>
    [JsonPropertyName("counted_through")]
    public required DateTimeOffset CountedThrough { get; init; }

    /// <summary>The <c>freshness</c> property.</summary>
    [JsonPropertyName("freshness")]
    public required McpUsageFreshness Freshness { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpUsageCoverage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CountedFrom, other.CountedFrom)
        && global::Hyperfluid.Equality.Equal(CountedThrough, other.CountedThrough)
        && global::Hyperfluid.Equality.Equal(Freshness, other.Freshness)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CountedFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(CountedThrough));
        hash.Add(global::Hyperfluid.Equality.Hash(Freshness));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
