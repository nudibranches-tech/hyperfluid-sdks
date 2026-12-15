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
/// Who is on a product: the people of its two teams.
/// </summary>
public sealed partial record ProductPeople
{
    /// <summary>The <c>owner_team</c> property.</summary>
    [JsonPropertyName("owner_team")]
    public Team? OwnerTeam { get; init; }

    /// <summary>
    /// The people of the owner team, then the technical team's.
    /// </summary>
    [JsonPropertyName("people")]
    public required IReadOnlyList<ProductPerson> People { get; init; }

    /// <summary>The <c>technical_team</c> property.</summary>
    [JsonPropertyName("technical_team")]
    public Team? TechnicalTeam { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProductPeople? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OwnerTeam, other.OwnerTeam)
        && global::Hyperfluid.Equality.Equal(People, other.People)
        && global::Hyperfluid.Equality.Equal(TechnicalTeam, other.TechnicalTeam)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerTeam));
        hash.Add(global::Hyperfluid.Equality.Hash(People));
        hash.Add(global::Hyperfluid.Equality.Hash(TechnicalTeam));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
