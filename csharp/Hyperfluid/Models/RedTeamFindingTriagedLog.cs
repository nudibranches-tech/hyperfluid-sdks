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
/// Audit payload for a member's triage of a Red Team finding (ADR-0066 S6).
/// Ids, states and the acceptance date only: never the finding's text, and
/// never the member's reason (the module's triage trail holds it).
/// </summary>
public sealed partial record RedTeamFindingTriagedLog
{
    /// <summary>The <c>accepted_until</c> property.</summary>
    [JsonPropertyName("accepted_until")]
    public DateTimeOffset? AcceptedUntil { get; init; }

    /// <summary>
    /// <c>open</c>, <c>accepted_risk</c>, <c>fixed</c> or <c>false_positive</c>.
    /// </summary>
    [JsonPropertyName("from_state")]
    public required string FromState { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// The finding identity (<c>red_team_finding_identities.id</c>).
    /// </summary>
    [JsonPropertyName("identity_id")]
    public required Guid IdentityId { get; init; }

    /// <summary>
    /// Present on an owner validation: <c>true</c> recorded, <c>false</c> withdrawn.
    /// </summary>
    [JsonPropertyName("owner_validated")]
    public bool? OwnerValidated { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>to_state</c> property.</summary>
    [JsonPropertyName("to_state")]
    public required string ToState { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamFindingTriagedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptedUntil, other.AcceptedUntil)
        && global::Hyperfluid.Equality.Equal(FromState, other.FromState)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(IdentityId, other.IdentityId)
        && global::Hyperfluid.Equality.Equal(OwnerValidated, other.OwnerValidated)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(ToState, other.ToState)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUntil));
        hash.Add(global::Hyperfluid.Equality.Hash(FromState));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(IdentityId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerValidated));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ToState));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
