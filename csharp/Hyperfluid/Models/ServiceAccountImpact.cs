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
/// The service account a <c>service_account_access</c> request is for.
/// </summary>
public sealed partial record ServiceAccountImpact
{
    /// <summary>
    /// Members who can use the account's credentials or change it.
    /// </summary>
    [JsonPropertyName("can_act_as")]
    public required int CanActAs { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>sponsor</c> property.</summary>
    [JsonPropertyName("sponsor")]
    public PersonName? Sponsor { get; init; }

    /// <summary>
    /// Today's allows of the sponsor cover everything the request asks, for
    /// as long as it asks.
    /// </summary>
    [JsonPropertyName("within_sponsor_access")]
    public required bool WithinSponsorAccess { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountImpact? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanActAs, other.CanActAs)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Sponsor, other.Sponsor)
        && global::Hyperfluid.Equality.Equal(WithinSponsorAccess, other.WithinSponsorAccess)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanActAs));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Sponsor));
        hash.Add(global::Hyperfluid.Equality.Hash(WithinSponsorAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
