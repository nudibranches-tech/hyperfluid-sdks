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
/// What a product's Spec may declare as resources, as the organization offers it now.
/// </summary>
public sealed partial record ResourceKindsView
{
    /// <summary>The <c>kinds</c> property.</summary>
    [JsonPropertyName("kinds")]
    public required IReadOnlyList<ResourceKindView> Kinds { get; init; }

    /// <summary>
    /// The models a <c>model</c> resource may name.
    /// </summary>
    [JsonPropertyName("models")]
    public required IReadOnlyList<OfferedModelView> Models { get; init; }

    /// <summary>
    /// What every resource name of the product starts with (<c>ygg-&lt;product&gt;-</c>).
    /// </summary>
    [JsonPropertyName("name_prefix")]
    public required string NamePrefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceKindsView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kinds, other.Kinds)
        && global::Hyperfluid.Equality.Equal(Models, other.Models)
        && global::Hyperfluid.Equality.Equal(NamePrefix, other.NamePrefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kinds));
        hash.Add(global::Hyperfluid.Equality.Hash(Models));
        hash.Add(global::Hyperfluid.Equality.Hash(NamePrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
