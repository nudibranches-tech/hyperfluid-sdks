// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AccessRequestResponse</c> object.</summary>
public sealed partial record AccessRequestResponse
{
    /// <summary>The <c>approvals</c> property.</summary>
    [JsonPropertyName("approvals")]
    public required IReadOnlyList<ApprovalView> Approvals { get; init; }

    /// <summary>
    /// The caller opened it and it still awaits a decision.
    /// </summary>
    [JsonPropertyName("can_cancel")]
    public required bool CanCancel { get; init; }

    /// <summary>
    /// The caller may approve, reject or retry it.
    /// </summary>
    [JsonPropertyName("can_decide")]
    public required bool CanDecide { get; init; }

    /// <summary>The <c>closure</c> property.</summary>
    [JsonPropertyName("closure")]
    public RequestClosure? Closure { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>decided_at</c> property.</summary>
    [JsonPropertyName("decided_at")]
    public DateTimeOffset? DecidedAt { get; init; }

    /// <summary>
    /// The platform team made the decision (approved or rejected it).
    /// </summary>
    [JsonPropertyName("decided_by_platform")]
    public required bool DecidedByPlatform { get; init; }

    /// <summary>
    /// The organization's endorsements are in and the platform team decides
    /// (or decided) next; absent for a request that never went there.
    /// </summary>
    [JsonPropertyName("escalated_at")]
    public DateTimeOffset? EscalatedAt { get; init; }

    /// <summary>
    /// When an open request expires (14 days after it was opened).
    /// </summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>
    /// An equal request was already open: this is that one.
    /// </summary>
    [JsonPropertyName("folded")]
    public required bool Folded { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>justification</c> property.</summary>
    [JsonPropertyName("justification")]
    public required string Justification { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required RequestKind Kind { get; init; }

    /// <summary>The <c>last_error</c> property.</summary>
    [JsonPropertyName("last_error")]
    public string? LastError { get; init; }

    /// <summary>
    /// The platform team decides it after the organization's endorsements: a
    /// product or a quota always, an API key limit when it asks for more than
    /// the platform's own ceiling.
    /// </summary>
    [JsonPropertyName("needs_platform")]
    public required bool NeedsPlatform { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>payload</c> property.</summary>
    [JsonPropertyName("payload")]
    public required RequestPayload Payload { get; init; }

    /// <summary>The <c>rejection_reason</c> property.</summary>
    [JsonPropertyName("rejection_reason")]
    public string? RejectionReason { get; init; }

    /// <summary>The <c>requester</c> property.</summary>
    [JsonPropertyName("requester")]
    public required PersonView Requester { get; init; }

    /// <summary>
    /// Distinct approvers the request needs (the count taken at creation; a
    /// decision uses the stricter of it and the rule today).
    /// </summary>
    [JsonPropertyName("required_approvals")]
    public required int RequiredApprovals { get; init; }

    /// <summary>
    /// What applying it produced, e.g. <c>{"grant_id": ...}</c> or <c>{"already_held": true}</c>.
    /// </summary>
    [JsonPropertyName("result")]
    public IReadOnlyDictionary<string, JsonNode>? Result { get; init; }

    /// <summary>The <c>rule_key</c> property.</summary>
    [JsonPropertyName("rule_key")]
    public required ApprovalRuleKey RuleKey { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required RequestState State { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approvals, other.Approvals)
        && global::Hyperfluid.Equality.Equal(CanCancel, other.CanCancel)
        && global::Hyperfluid.Equality.Equal(CanDecide, other.CanDecide)
        && global::Hyperfluid.Equality.Equal(Closure, other.Closure)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DecidedAt, other.DecidedAt)
        && global::Hyperfluid.Equality.Equal(DecidedByPlatform, other.DecidedByPlatform)
        && global::Hyperfluid.Equality.Equal(EscalatedAt, other.EscalatedAt)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Folded, other.Folded)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Justification, other.Justification)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LastError, other.LastError)
        && global::Hyperfluid.Equality.Equal(NeedsPlatform, other.NeedsPlatform)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Payload, other.Payload)
        && global::Hyperfluid.Equality.Equal(RejectionReason, other.RejectionReason)
        && global::Hyperfluid.Equality.Equal(Requester, other.Requester)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(RuleKey, other.RuleKey)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approvals));
        hash.Add(global::Hyperfluid.Equality.Hash(CanCancel));
        hash.Add(global::Hyperfluid.Equality.Hash(CanDecide));
        hash.Add(global::Hyperfluid.Equality.Hash(Closure));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(EscalatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Folded));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Justification));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LastError));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Payload));
        hash.Add(global::Hyperfluid.Equality.Hash(RejectionReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Requester));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleKey));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
