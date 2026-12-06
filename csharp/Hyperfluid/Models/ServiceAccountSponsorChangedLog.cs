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
/// The sponsor of a service account changed (ADR-0077 cycle 2, B18).
/// </summary>
public sealed partial record ServiceAccountSponsorChangedLog
{
    /// <summary>
    /// <c>user:&lt;id&gt;</c> or <c>service_account:&lt;id&gt;</c> of whoever made the change.
    /// </summary>
    [JsonPropertyName("changed_by")]
    public required string ChangedBy { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The sponsor before, absent when the account had none.
    /// </summary>
    [JsonPropertyName("previous_sponsor_id")]
    public Guid? PreviousSponsorId { get; init; }

    /// <summary>
    /// Request-born grants of the account the new sponsor does not hold, which
    /// the change removed.
    /// </summary>
    [JsonPropertyName("removed_grants")]
    public required int RemovedGrants { get; init; }

    /// <summary>The <c>service_account_id</c> property.</summary>
    [JsonPropertyName("service_account_id")]
    public required Guid ServiceAccountId { get; init; }

    /// <summary>
    /// The sponsor after.
    /// </summary>
    [JsonPropertyName("sponsor_id")]
    public required Guid SponsorId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountSponsorChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChangedBy, other.ChangedBy)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PreviousSponsorId, other.PreviousSponsorId)
        && global::Hyperfluid.Equality.Equal(RemovedGrants, other.RemovedGrants)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(SponsorId, other.SponsorId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousSponsorId));
        hash.Add(global::Hyperfluid.Equality.Hash(RemovedGrants));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(SponsorId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
