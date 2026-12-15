// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>Spec</c> object.</summary>
public sealed partial record Spec
{
    /// <summary>The <c>edges</c> property.</summary>
    [JsonPropertyName("edges")]
    public EdgeSpec? Edges { get; init; }

    /// <summary>The <c>functional</c> property.</summary>
    [JsonPropertyName("functional")]
    public FunctionalSpec? Functional { get; init; }

    /// <summary>The <c>infra</c> property.</summary>
    [JsonPropertyName("infra")]
    public InfraSpec? Infra { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public ProductSpec? Product { get; init; }

    /// <summary>The <c>technical</c> property.</summary>
    [JsonPropertyName("technical")]
    public TechnicalSpec? Technical { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Spec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Edges, other.Edges)
        && global::Hyperfluid.Equality.Equal(Functional, other.Functional)
        && global::Hyperfluid.Equality.Equal(Infra, other.Infra)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(Technical, other.Technical)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Edges));
        hash.Add(global::Hyperfluid.Equality.Hash(Functional));
        hash.Add(global::Hyperfluid.Equality.Hash(Infra));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(Technical));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
