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
/// The human-facing half of a product's Spec that is not a feature's: its Roles, Journeys and
/// Vocabulary, and the languages it speaks.
/// </summary>
public sealed partial record ProductSpec
{
    /// <summary>The <c>journeys</c> property.</summary>
    [JsonPropertyName("journeys")]
    public IReadOnlyList<Journey>? Journeys { get; init; }

    /// <summary>
    /// The languages the product declares (<c>languages: [en, fr]</c> in <c>project.md</c>'s front matter).
    /// </summary>
    [JsonPropertyName("languages")]
    public IReadOnlyList<string>? Languages { get; init; }

    /// <summary>The <c>roles</c> property.</summary>
    [JsonPropertyName("roles")]
    public IReadOnlyList<SpecRole>? Roles { get; init; }

    /// <summary>The <c>terms</c> property.</summary>
    [JsonPropertyName("terms")]
    public IReadOnlyList<Term>? Terms { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProductSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Journeys, other.Journeys)
        && global::Hyperfluid.Equality.Equal(Languages, other.Languages)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(Terms, other.Terms)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Journeys));
        hash.Add(global::Hyperfluid.Equality.Hash(Languages));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(Terms));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
