// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamIdentityResponse</c> object.</summary>
public sealed partial record RedTeamIdentityResponse
{
    /// <summary>
    /// The latest complete, unscoped tracked run of the repository did not
    /// report this finding. Absence is never "fixed": only a member closes a
    /// finding (D9).
    /// </summary>
    [JsonPropertyName("absent_from_last_complete_run")]
    public required bool AbsentFromLastCompleteRun { get; init; }

    /// <summary>The <c>accepted_until</c> property.</summary>
    [JsonPropertyName("accepted_until")]
    public DateTimeOffset? AcceptedUntil { get; init; }

    /// <summary>The <c>fingerprint</c> property.</summary>
    [JsonPropertyName("fingerprint")]
    public required string Fingerprint { get; init; }

    /// <summary>The <c>first_seen_run_id</c> property.</summary>
    [JsonPropertyName("first_seen_run_id")]
    public required Guid FirstSeenRunId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_overall_severity</c> property.</summary>
    [JsonPropertyName("last_overall_severity")]
    public RedTeamSeverity? LastOverallSeverity { get; init; }

    /// <summary>The <c>last_seen_run_id</c> property.</summary>
    [JsonPropertyName("last_seen_run_id")]
    public required Guid LastSeenRunId { get; init; }

    /// <summary>The <c>last_verdict</c> property.</summary>
    [JsonPropertyName("last_verdict")]
    public required Verdict LastVerdict { get; init; }

    /// <summary>The <c>owner_validated_at</c> property.</summary>
    [JsonPropertyName("owner_validated_at")]
    public DateTimeOffset? OwnerValidatedAt { get; init; }

    /// <summary>
    /// A member validated this <c>needs_validation</c> lead by following its
    /// plan. The verdict the audit produced is unchanged.
    /// </summary>
    [JsonPropertyName("owner_validated_by")]
    public Guid? OwnerValidatedBy { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>triage_at</c> property.</summary>
    [JsonPropertyName("triage_at")]
    public DateTimeOffset? TriageAt { get; init; }

    /// <summary>The <c>triage_by</c> property.</summary>
    [JsonPropertyName("triage_by")]
    public Guid? TriageBy { get; init; }

    /// <summary>
    /// The reason of the last triage change, as the member wrote it
    /// (scrubbed). The full trail is <c>GET /findings/{identity_id}/events</c>.
    /// </summary>
    [JsonPropertyName("triage_reason")]
    public string? TriageReason { get; init; }

    /// <summary>The <c>triage_state</c> property.</summary>
    [JsonPropertyName("triage_state")]
    public RedTeamTriageState? TriageState { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamIdentityResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AbsentFromLastCompleteRun, other.AbsentFromLastCompleteRun)
        && global::Hyperfluid.Equality.Equal(AcceptedUntil, other.AcceptedUntil)
        && global::Hyperfluid.Equality.Equal(Fingerprint, other.Fingerprint)
        && global::Hyperfluid.Equality.Equal(FirstSeenRunId, other.FirstSeenRunId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastOverallSeverity, other.LastOverallSeverity)
        && global::Hyperfluid.Equality.Equal(LastSeenRunId, other.LastSeenRunId)
        && global::Hyperfluid.Equality.Equal(LastVerdict, other.LastVerdict)
        && global::Hyperfluid.Equality.Equal(OwnerValidatedAt, other.OwnerValidatedAt)
        && global::Hyperfluid.Equality.Equal(OwnerValidatedBy, other.OwnerValidatedBy)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(TriageAt, other.TriageAt)
        && global::Hyperfluid.Equality.Equal(TriageBy, other.TriageBy)
        && global::Hyperfluid.Equality.Equal(TriageReason, other.TriageReason)
        && global::Hyperfluid.Equality.Equal(TriageState, other.TriageState)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AbsentFromLastCompleteRun));
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUntil));
        hash.Add(global::Hyperfluid.Equality.Hash(Fingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSeenRunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastOverallSeverity));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSeenRunId));
        hash.Add(global::Hyperfluid.Equality.Hash(LastVerdict));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerValidatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerValidatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(TriageAt));
        hash.Add(global::Hyperfluid.Equality.Hash(TriageBy));
        hash.Add(global::Hyperfluid.Equality.Hash(TriageReason));
        hash.Add(global::Hyperfluid.Equality.Hash(TriageState));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
