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
/// The requester gave access back (ADR-0077 cycle 2, B11): the writes of the
/// request and of the renewals chained to it were undone on the slot, and the
/// renewals still waiting were cancelled in the same transaction.
/// </summary>
public sealed partial record AccessRelinquishedLog
{
    /// <summary>
    /// The open or approved renewals that were cancelled with it.
    /// </summary>
    [JsonPropertyName("cancelled_request_ids")]
    public IReadOnlyList<Guid>? CancelledRequestIds { get; init; }

    /// <summary>
    /// The grant the slot was held by.
    /// </summary>
    [JsonPropertyName("grant_id")]
    public required Guid GrantId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// <c>relinquished</c> (the grant was deleted) or <c>reverted</c> (an earlier writer
    /// outside the chain still holds the slot, so its end came back).
    /// </summary>
    [JsonPropertyName("outcome")]
    public required string Outcome { get; init; }

    /// <summary>
    /// The request the member gave back.
    /// </summary>
    [JsonPropertyName("request_id")]
    public required Guid RequestId { get; init; }

    /// <summary>The <c>requester_id</c> property.</summary>
    [JsonPropertyName("requester_id")]
    public required Guid RequesterId { get; init; }

    /// <summary>
    /// The end the slot went back to, for <c>reverted</c>; absent when the earlier
    /// writer's access has no end.
    /// </summary>
    [JsonPropertyName("restored_expires_at")]
    public DateTimeOffset? RestoredExpiresAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRelinquishedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CancelledRequestIds, other.CancelledRequestIds)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(RequesterId, other.RequesterId)
        && global::Hyperfluid.Equality.Equal(RestoredExpiresAt, other.RestoredExpiresAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CancelledRequestIds));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequesterId));
        hash.Add(global::Hyperfluid.Equality.Hash(RestoredExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
