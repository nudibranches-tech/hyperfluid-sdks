// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ContrastResult</c> object.</summary>
public sealed partial record ContrastResult
{
    /// <summary>The <c>bg</c> property.</summary>
    [JsonPropertyName("bg")]
    public required StyleToken Bg { get; init; }

    /// <summary>The <c>fg</c> property.</summary>
    [JsonPropertyName("fg")]
    public required StyleToken Fg { get; init; }

    /// <summary>The <c>min</c> property.</summary>
    [JsonPropertyName("min")]
    public required double Min { get; init; }

    /// <summary>The <c>pass</c> property.</summary>
    [JsonPropertyName("pass")]
    public required bool Pass { get; init; }

    /// <summary>
    /// Floored to two decimals.
    /// </summary>
    [JsonPropertyName("ratio")]
    public required double Ratio { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContrastResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bg, other.Bg)
        && global::Hyperfluid.Equality.Equal(Fg, other.Fg)
        && global::Hyperfluid.Equality.Equal(Min, other.Min)
        && global::Hyperfluid.Equality.Equal(Pass, other.Pass)
        && global::Hyperfluid.Equality.Equal(Ratio, other.Ratio)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bg));
        hash.Add(global::Hyperfluid.Equality.Hash(Fg));
        hash.Add(global::Hyperfluid.Equality.Hash(Min));
        hash.Add(global::Hyperfluid.Equality.Hash(Pass));
        hash.Add(global::Hyperfluid.Equality.Hash(Ratio));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
