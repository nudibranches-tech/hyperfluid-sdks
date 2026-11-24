// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamSeverityCounts</c> object.</summary>
public sealed partial record RedTeamSeverityCounts
{
    /// <summary>The <c>critical</c> property.</summary>
    [JsonPropertyName("critical")]
    public required int Critical { get; init; }

    /// <summary>The <c>high</c> property.</summary>
    [JsonPropertyName("high")]
    public required int High { get; init; }

    /// <summary>The <c>informational</c> property.</summary>
    [JsonPropertyName("informational")]
    public required int Informational { get; init; }

    /// <summary>The <c>low</c> property.</summary>
    [JsonPropertyName("low")]
    public required int Low { get; init; }

    /// <summary>The <c>medium</c> property.</summary>
    [JsonPropertyName("medium")]
    public required int Medium { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamSeverityCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Critical, other.Critical)
        && global::Hyperfluid.Equality.Equal(High, other.High)
        && global::Hyperfluid.Equality.Equal(Informational, other.Informational)
        && global::Hyperfluid.Equality.Equal(Low, other.Low)
        && global::Hyperfluid.Equality.Equal(Medium, other.Medium)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Critical));
        hash.Add(global::Hyperfluid.Equality.Hash(High));
        hash.Add(global::Hyperfluid.Equality.Hash(Informational));
        hash.Add(global::Hyperfluid.Equality.Hash(Low));
        hash.Add(global::Hyperfluid.Equality.Hash(Medium));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
