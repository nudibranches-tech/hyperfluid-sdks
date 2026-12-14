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
/// Where a finding is on the render, in CSS pixels of its width.
/// </summary>
public sealed partial record FindingBox
{
    /// <summary>The <c>h</c> property.</summary>
    [JsonPropertyName("h")]
    public required int H { get; init; }

    /// <summary>The <c>w</c> property.</summary>
    [JsonPropertyName("w")]
    public required int W { get; init; }

    /// <summary>The <c>x</c> property.</summary>
    [JsonPropertyName("x")]
    public required int X { get; init; }

    /// <summary>The <c>y</c> property.</summary>
    [JsonPropertyName("y")]
    public required int Y { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FindingBox? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(H, other.H)
        && global::Hyperfluid.Equality.Equal(W, other.W)
        && global::Hyperfluid.Equality.Equal(X, other.X)
        && global::Hyperfluid.Equality.Equal(Y, other.Y)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(H));
        hash.Add(global::Hyperfluid.Equality.Hash(W));
        hash.Add(global::Hyperfluid.Equality.Hash(X));
        hash.Add(global::Hyperfluid.Equality.Hash(Y));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
