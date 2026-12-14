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
/// An arrow of the diagram.
/// </summary>
public sealed partial record ArchLink
{
    /// <summary>The <c>declared_in</c> property.</summary>
    [JsonPropertyName("declared_in")]
    public required FactOrigin DeclaredIn { get; init; }

    /// <summary>
    /// A part's slug, or <c>users</c>.
    /// </summary>
    [JsonPropertyName("from")]
    public required string From { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required LinkKind Kind { get; init; }

    /// <summary>
    /// <c>:8000</c>, a version range.
    /// </summary>
    [JsonPropertyName("label")]
    public string? Label { get; init; }

    /// <summary>
    /// <c>uses</c> another product's Interface: that product.
    /// </summary>
    [JsonPropertyName("product")]
    public string? Product { get; init; }

    /// <summary>
    /// A part's slug, a database's or resource's id, or an Interface's key.
    /// </summary>
    [JsonPropertyName("to")]
    public required string To { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchLink? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DeclaredIn, other.DeclaredIn)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DeclaredIn));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
