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
/// An edge the Change adds, removes or modifies.
/// </summary>
public sealed partial record PlanEdge
{
    /// <summary>The <c>from</c> property.</summary>
    [JsonPropertyName("from")]
    public required string From { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required DeltaOp Op { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public string? Product { get; init; }

    /// <summary>The <c>range</c> property.</summary>
    [JsonPropertyName("range")]
    public string? Range { get; init; }

    /// <summary>The <c>to</c> property.</summary>
    [JsonPropertyName("to")]
    public required string To { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public required EdgeType Type { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlanEdge? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(Range, other.Range)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(Range));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
