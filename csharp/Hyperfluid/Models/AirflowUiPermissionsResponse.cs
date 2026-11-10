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
/// The last sync of IAM grants onto the environment's Keycloak roles. The
/// operator re-runs it on every reconcile (at least every 5 minutes), so a
/// grant change reaches Airflow within that delay.
/// </summary>
public sealed partial record AirflowUiPermissionsResponse
{
    /// <summary>
    /// Revision of the grants now applied in Keycloak — equal to the
    /// <c>revision</c> of the internal <c>ui-permissions</c> read at that time.
    /// </summary>
    [JsonPropertyName("applied_revision")]
    public string? AppliedRevision { get; init; }

    /// <summary>
    /// Why the last sync failed; absent when it succeeded.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// When the last successful sync ran (RFC 3339).
    /// </summary>
    [JsonPropertyName("synced_at")]
    public string? SyncedAt { get; init; }

    /// <summary>
    /// Principals granted in IAM with no account in the organization's realm
    /// yet (they have never signed in); they get their access on a later sync.
    /// </summary>
    [JsonPropertyName("unresolved_principals")]
    public required int UnresolvedPrincipals { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowUiPermissionsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppliedRevision, other.AppliedRevision)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(SyncedAt, other.SyncedAt)
        && global::Hyperfluid.Equality.Equal(UnresolvedPrincipals, other.UnresolvedPrincipals)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppliedRevision));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UnresolvedPrincipals));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
