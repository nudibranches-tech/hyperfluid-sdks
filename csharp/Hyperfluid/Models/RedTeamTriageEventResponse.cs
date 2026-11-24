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
/// One event of an identity's triage trail.
/// </summary>
public sealed partial record RedTeamTriageEventResponse
{
    /// <summary>The <c>accepted_until</c> property.</summary>
    [JsonPropertyName("accepted_until")]
    public DateTimeOffset? AcceptedUntil { get; init; }

    /// <summary>
    /// The member, for <c>user</c> and <c>service_account</c>; absent for a run or the
    /// sweep.
    /// </summary>
    [JsonPropertyName("actor_id")]
    public Guid? ActorId { get; init; }

    /// <summary>The <c>actor_kind</c> property.</summary>
    [JsonPropertyName("actor_kind")]
    public required RedTeamTriageActorKind ActorKind { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>from_state</c> property.</summary>
    [JsonPropertyName("from_state")]
    public RedTeamTriageState? FromState { get; init; }

    /// <summary>The <c>from_verdict</c> property.</summary>
    [JsonPropertyName("from_verdict")]
    public Verdict? FromVerdict { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>identity_id</c> property.</summary>
    [JsonPropertyName("identity_id")]
    public required Guid IdentityId { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required RedTeamTriageEventKind Kind { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// The run, for <c>reopen</c> and <c>verdict_change</c>.
    /// </summary>
    [JsonPropertyName("run_id")]
    public Guid? RunId { get; init; }

    /// <summary>The <c>to_state</c> property.</summary>
    [JsonPropertyName("to_state")]
    public required RedTeamTriageState ToState { get; init; }

    /// <summary>The <c>to_verdict</c> property.</summary>
    [JsonPropertyName("to_verdict")]
    public Verdict? ToVerdict { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamTriageEventResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptedUntil, other.AcceptedUntil)
        && global::Hyperfluid.Equality.Equal(ActorId, other.ActorId)
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(FromState, other.FromState)
        && global::Hyperfluid.Equality.Equal(FromVerdict, other.FromVerdict)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IdentityId, other.IdentityId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(ToState, other.ToState)
        && global::Hyperfluid.Equality.Equal(ToVerdict, other.ToVerdict)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUntil));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorId));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FromState));
        hash.Add(global::Hyperfluid.Equality.Hash(FromVerdict));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IdentityId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(ToState));
        hash.Add(global::Hyperfluid.Equality.Hash(ToVerdict));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
