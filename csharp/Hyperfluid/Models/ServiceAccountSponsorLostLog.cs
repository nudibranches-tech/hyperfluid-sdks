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
/// The sponsor of a service account is gone (no user, no longer a member) or no
/// longer holds <c>service_account:update</c> on it (ADR-0077 cycle 2, B20). One
/// record per account, when the sponsor watch first notices.
/// </summary>
public sealed partial record ServiceAccountSponsorLostLog
{
    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// <c>no_sponsor</c>, <c>left_organization</c> or <c>cannot_update_account</c>.
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>service_account_id</c> property.</summary>
    [JsonPropertyName("service_account_id")]
    public required Guid ServiceAccountId { get; init; }

    /// <summary>
    /// The sponsor who was lost; absent when the user row is gone.
    /// </summary>
    [JsonPropertyName("sponsor_id")]
    public Guid? SponsorId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountSponsorLostLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(SponsorId, other.SponsorId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(SponsorId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
