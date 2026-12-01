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
/// Audit payload for an organization admin's SFTP exposure change. Recorded
/// once per request that moves at least one zone, before any zone is written;
/// a request that moves none records nothing.
/// </summary>
/// <remarks>
/// Zones can disagree before the change (one written by an earlier request,
/// another not reached by the feature sync yet), so the previous exposure is
/// recorded per zone rather than as one value. Zones already at the requested
/// exposure are left out: they did not change.
/// </remarks>
public sealed partial record SftpExposureChangedLog
{
    /// <summary>
    /// The caller's validated Keycloak subject, the same value as the
    /// entry's <c>oauth_id</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required Guid Actor { get; init; }

    /// <summary>The <c>exposure</c> property.</summary>
    [JsonPropertyName("exposure")]
    public required SftpExposureSetting Exposure { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The zones the change moves, primary zone first.
    /// </summary>
    [JsonPropertyName("zones")]
    public required IReadOnlyList<SftpZoneExposureChange> Zones { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpExposureChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(Exposure, other.Exposure)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Zones, other.Zones)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposure));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Zones));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
