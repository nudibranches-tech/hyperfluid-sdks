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
/// A drafted Spec, by capability: the files a Change writes are per capability, which a flat
/// <c>Spec</c> cannot say.
/// </summary>
public sealed partial record DraftSpec
{
    /// <summary>The <c>capabilities</c> property.</summary>
    [JsonPropertyName("capabilities")]
    public required IReadOnlyList<DraftCapability> Capabilities { get; init; }

    /// <summary>
    /// The ordered steps a Role takes through Needs and Screens (<c>project.md</c>'s Journeys).
    /// </summary>
    [JsonPropertyName("journeys")]
    public IReadOnlyList<Journey>? Journeys { get; init; }

    /// <summary>
    /// Who uses the product (<c>project.md</c>'s Roles, ADR-0060 D14).
    /// </summary>
    [JsonPropertyName("roles")]
    public IReadOnlyList<SpecRole>? Roles { get; init; }

    /// <summary>
    /// The words of the product (<c>project.md</c>'s Vocabulary).
    /// </summary>
    [JsonPropertyName("terms")]
    public IReadOnlyList<Term>? Terms { get; init; }

    /// <summary>
    /// The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
    /// written to the repository: a product is created from one version, the others are kept
    /// beside it ([<c>super::versions::NextVersion</c>]).
    /// </summary>
    [JsonPropertyName("versions")]
    public IReadOnlyList<DraftVersion>? Versions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capabilities, other.Capabilities)
        && global::Hyperfluid.Equality.Equal(Journeys, other.Journeys)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(Terms, other.Terms)
        && global::Hyperfluid.Equality.Equal(Versions, other.Versions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capabilities));
        hash.Add(global::Hyperfluid.Equality.Hash(Journeys));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(Terms));
        hash.Add(global::Hyperfluid.Equality.Hash(Versions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
