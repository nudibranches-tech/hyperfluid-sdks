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
/// One permission a session's agent asked its owner for, and what became of it.
/// </summary>
public sealed partial record CodeAccessAsk
{
    /// <summary>
    /// On a decision's answer: the agent could not be told of it, the owner
    /// should write to it.
    /// </summary>
    [JsonPropertyName("agent_not_told")]
    public bool? AgentNotTold { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>decided_at</c> property.</summary>
    [JsonPropertyName("decided_at")]
    public DateTimeOffset? DecidedAt { get; init; }

    /// <summary>
    /// The owner's note to the agent.
    /// </summary>
    [JsonPropertyName("decision_note")]
    public string? DecisionNote { get; init; }

    /// <summary>
    /// On a granted ask, the scopes granted, the one asked for or narrower
    /// ones; empty is organization-wide. The access lasts until the session is
    /// deleted.
    /// </summary>
    [JsonPropertyName("granted_scopes")]
    public IReadOnlyList<string>? GrantedScopes { get; init; }

    /// <summary>
    /// Shared by the permissions the agent asked for together.
    /// </summary>
    [JsonPropertyName("group_id")]
    public required Guid GroupId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// On a pending ask listed by the session's owner who may decide it:
    /// whether they hold the permission on the scope asked for, so they can
    /// give it as asked.
    /// </summary>
    [JsonPropertyName("owner_can_grant")]
    public bool? OwnerCanGrant { get; init; }

    /// <summary>
    /// The permission key (<c>container_app:read</c>).
    /// </summary>
    [JsonPropertyName("permission")]
    public required string Permission { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>
    /// The queued message that resumes the agent with its group's decisions,
    /// until delivered: the agent acknowledges it once it read them itself.
    /// </summary>
    [JsonPropertyName("resume_id")]
    public Guid? ResumeId { get; init; }

    /// <summary>
    /// The scope asked for; absent is organization-wide.
    /// </summary>
    [JsonPropertyName("scope")]
    public string? Scope { get; init; }

    /// <summary>The <c>session_id</c> property.</summary>
    [JsonPropertyName("session_id")]
    public required Guid SessionId { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required CodeAccessAskStateDto State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeAccessAsk? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentNotTold, other.AgentNotTold)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DecidedAt, other.DecidedAt)
        && global::Hyperfluid.Equality.Equal(DecisionNote, other.DecisionNote)
        && global::Hyperfluid.Equality.Equal(GrantedScopes, other.GrantedScopes)
        && global::Hyperfluid.Equality.Equal(GroupId, other.GroupId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OwnerCanGrant, other.OwnerCanGrant)
        && global::Hyperfluid.Equality.Equal(Permission, other.Permission)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(ResumeId, other.ResumeId)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentNotTold));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionNote));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantedScopes));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerCanGrant));
        hash.Add(global::Hyperfluid.Equality.Hash(Permission));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(ResumeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
