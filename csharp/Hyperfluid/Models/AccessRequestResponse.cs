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
    /// <summary>
    /// When it was applied.
    /// </summary>
    [JsonPropertyName("applied_at")]
    public DateTimeOffset? AppliedAt { get; init; }

    /// <summary>The <c>applied_effect</c> property.</summary>
    [JsonPropertyName("applied_effect")]
    public AppliedEffect? AppliedEffect { get; init; }

    /// <summary>
    /// Who approved, with their addresses. Empty when the caller is the
    /// requester: they get <c>approvals_count</c>, and <c>approver_names</c> where the
    /// organization lets them see names, never an address.
    /// </summary>
    [JsonPropertyName("approvals")]
    public required IReadOnlyList<ApprovalView> Approvals { get; init; }

    /// <summary>
    /// Approvals recorded so far, for every reader.
    /// </summary>
    [JsonPropertyName("approvals_count")]
    public required int ApprovalsCount { get; init; }

    /// <summary>
    /// The approvers who approved, by name and without an address. Only for the
    /// requester, only for ordinary access on an environment (or the whole
    /// organization) they can read, and only when the organization lets
    /// requesters see names.
    /// </summary>
    [JsonPropertyName("approver_names")]
    public IReadOnlyList<PersonRef>? ApproverNames { get; init; }

    /// <summary>The <c>asked_payload</c> property.</summary>
    [JsonPropertyName("asked_payload")]
    public RequestPayload? AskedPayload { get; init; }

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

    /// <summary>
    /// The caller may approve it for less than was asked.
    /// </summary>
    [JsonPropertyName("can_narrow")]
    public required bool CanNarrow { get; init; }

    /// <summary>
    /// The caller may give back the access this request, or a renewal chained
    /// to it, wrote and that nobody extended since (<c>POST .../relinquish</c>).
    /// </summary>
    [JsonPropertyName("can_relinquish")]
    public required bool CanRelinquish { get; init; }

    /// <summary>
    /// The caller opened it, it still waits on the organization's approvers,
    /// and a reminder is due: a day after it was opened, then a day after each
    /// reminder. The daily cap across requests is checked when reminding.
    /// </summary>
    [JsonPropertyName("can_remind")]
    public required bool CanRemind { get; init; }

    /// <summary>
    /// The caller opened it, it was applied with an end, and a renewal may be
    /// asked: a new request linked to this one (<c>POST .../renew</c>). The slot's
    /// extension cap is checked when asking.
    /// </summary>
    [JsonPropertyName("can_renew")]
    public required bool CanRenew { get; init; }

    /// <summary>The <c>channel</c> property.</summary>
    [JsonPropertyName("channel")]
    public required RequestChannel Channel { get; init; }

    /// <summary>The <c>closure</c> property.</summary>
    [JsonPropertyName("closure")]
    public RequestClosure? Closure { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>decided_at</c> property.</summary>
    [JsonPropertyName("decided_at")]
    public DateTimeOffset? DecidedAt { get; init; }

    /// <summary>The <c>decided_by</c> property.</summary>
    [JsonPropertyName("decided_by")]
    public PersonRef? DecidedBy { get; init; }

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

    /// <summary>
    /// When the grant the request wrote or lengthened ends, as stored when it
    /// was applied. Absent for a grant with no end, for a request that wrote
    /// no grant, and for one applied before the end was recorded.
    /// </summary>
    [JsonPropertyName("grant_expires_at")]
    public DateTimeOffset? GrantExpiresAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The approvals that stopped counting (a narrowing, a loss of access, a
    /// member who left), by name. Empty for the requester.
    /// </summary>
    [JsonPropertyName("invalidated_approvals")]
    public required IReadOnlyList<InvalidatedApprovalView> InvalidatedApprovals { get; init; }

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

    /// <summary>
    /// The console path it was asked from, harbor-relative.
    /// </summary>
    [JsonPropertyName("origin_path")]
    public string? OriginPath { get; init; }

    /// <summary>
    /// The request this one extends (a renewal).
    /// </summary>
    [JsonPropertyName("parent_request_id")]
    public Guid? ParentRequestId { get; init; }

    /// <summary>The <c>payload</c> property.</summary>
    [JsonPropertyName("payload")]
    public required RequestPayload Payload { get; init; }

    /// <summary>
    /// The organization had fewer than two members who could approve it, so
    /// the platform team counts as its second approver: the organization's
    /// approvals stop one short of <c>required_approvals</c> and the platform team
    /// decides next.
    /// </summary>
    [JsonPropertyName("platform_second_approver")]
    public required bool PlatformSecondApprover { get; init; }

    /// <summary>
    /// The caller reads it as an auditor (<c>request:audit</c>), not as a party:
    /// every <c>can_*</c> is false and nothing in it can be acted on.
    /// </summary>
    [JsonPropertyName("read_only")]
    public required bool ReadOnly { get; init; }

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

    /// <summary>
    /// An approval on the request was given by the requester themselves.
    /// </summary>
    [JsonPropertyName("self_endorsed")]
    public required bool SelfEndorsed { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required RequestState State { get; init; }

    /// <summary>The <c>suggestion</c> property.</summary>
    [JsonPropertyName("suggestion")]
    public PermissionRequest? Suggestion { get; init; }

    /// <summary>
    /// The request that replaced this one: it closed <c>cancelled</c> when the
    /// requester asked again with other terms.
    /// </summary>
    [JsonPropertyName("superseded_by")]
    public Guid? SupersededBy { get; init; }

    /// <summary>The <c>untrusted_text</c> property.</summary>
    [JsonPropertyName("untrusted_text")]
    public required UntrustedText UntrustedText { get; init; }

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
        && global::Hyperfluid.Equality.Equal(AppliedAt, other.AppliedAt)
        && global::Hyperfluid.Equality.Equal(AppliedEffect, other.AppliedEffect)
        && global::Hyperfluid.Equality.Equal(Approvals, other.Approvals)
        && global::Hyperfluid.Equality.Equal(ApprovalsCount, other.ApprovalsCount)
        && global::Hyperfluid.Equality.Equal(ApproverNames, other.ApproverNames)
        && global::Hyperfluid.Equality.Equal(AskedPayload, other.AskedPayload)
        && global::Hyperfluid.Equality.Equal(CanCancel, other.CanCancel)
        && global::Hyperfluid.Equality.Equal(CanDecide, other.CanDecide)
        && global::Hyperfluid.Equality.Equal(CanNarrow, other.CanNarrow)
        && global::Hyperfluid.Equality.Equal(CanRelinquish, other.CanRelinquish)
        && global::Hyperfluid.Equality.Equal(CanRemind, other.CanRemind)
        && global::Hyperfluid.Equality.Equal(CanRenew, other.CanRenew)
        && global::Hyperfluid.Equality.Equal(Channel, other.Channel)
        && global::Hyperfluid.Equality.Equal(Closure, other.Closure)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DecidedAt, other.DecidedAt)
        && global::Hyperfluid.Equality.Equal(DecidedBy, other.DecidedBy)
        && global::Hyperfluid.Equality.Equal(DecidedByPlatform, other.DecidedByPlatform)
        && global::Hyperfluid.Equality.Equal(EscalatedAt, other.EscalatedAt)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Folded, other.Folded)
        && global::Hyperfluid.Equality.Equal(GrantExpiresAt, other.GrantExpiresAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InvalidatedApprovals, other.InvalidatedApprovals)
        && global::Hyperfluid.Equality.Equal(Justification, other.Justification)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LastError, other.LastError)
        && global::Hyperfluid.Equality.Equal(NeedsPlatform, other.NeedsPlatform)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OriginPath, other.OriginPath)
        && global::Hyperfluid.Equality.Equal(ParentRequestId, other.ParentRequestId)
        && global::Hyperfluid.Equality.Equal(Payload, other.Payload)
        && global::Hyperfluid.Equality.Equal(PlatformSecondApprover, other.PlatformSecondApprover)
        && global::Hyperfluid.Equality.Equal(ReadOnly, other.ReadOnly)
        && global::Hyperfluid.Equality.Equal(RejectionReason, other.RejectionReason)
        && global::Hyperfluid.Equality.Equal(Requester, other.Requester)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(RuleKey, other.RuleKey)
        && global::Hyperfluid.Equality.Equal(SelfEndorsed, other.SelfEndorsed)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Suggestion, other.Suggestion)
        && global::Hyperfluid.Equality.Equal(SupersededBy, other.SupersededBy)
        && global::Hyperfluid.Equality.Equal(UntrustedText, other.UntrustedText)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppliedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AppliedEffect));
        hash.Add(global::Hyperfluid.Equality.Hash(Approvals));
        hash.Add(global::Hyperfluid.Equality.Hash(ApprovalsCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverNames));
        hash.Add(global::Hyperfluid.Equality.Hash(AskedPayload));
        hash.Add(global::Hyperfluid.Equality.Hash(CanCancel));
        hash.Add(global::Hyperfluid.Equality.Hash(CanDecide));
        hash.Add(global::Hyperfluid.Equality.Hash(CanNarrow));
        hash.Add(global::Hyperfluid.Equality.Hash(CanRelinquish));
        hash.Add(global::Hyperfluid.Equality.Hash(CanRemind));
        hash.Add(global::Hyperfluid.Equality.Hash(CanRenew));
        hash.Add(global::Hyperfluid.Equality.Hash(Channel));
        hash.Add(global::Hyperfluid.Equality.Hash(Closure));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(EscalatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Folded));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InvalidatedApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(Justification));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LastError));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OriginPath));
        hash.Add(global::Hyperfluid.Equality.Hash(ParentRequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(Payload));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformSecondApprover));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(RejectionReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Requester));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleKey));
        hash.Add(global::Hyperfluid.Equality.Hash(SelfEndorsed));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Suggestion));
        hash.Add(global::Hyperfluid.Equality.Hash(SupersededBy));
        hash.Add(global::Hyperfluid.Equality.Hash(UntrustedText));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
