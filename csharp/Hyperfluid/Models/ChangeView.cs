// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ChangeView</c> object.</summary>
public sealed partial record ChangeView
{
    /// <summary>
    /// Other roles' open work that can go on in parallel (S5).
    /// </summary>
    [JsonPropertyName("also")]
    public required IReadOnlyList<YggNextAction> Also { get; init; }

    /// <summary>The <c>apply</c> property.</summary>
    [JsonPropertyName("apply")]
    public ApplyView? Apply { get; init; }

    /// <summary>The <c>approvals</c> property.</summary>
    [JsonPropertyName("approvals")]
    public required IReadOnlyList<YggApprovalView> Approvals { get; init; }

    /// <summary>
    /// <c>main</c> has commits the branch lacks: bring the Change up to date before it merges.
    /// </summary>
    [JsonPropertyName("behind")]
    public required bool Behind { get; init; }

    /// <summary>
    /// What stops putting the version in use now, as <c>GET …/readiness</c> lists it: <c>not_in_review</c>,
    /// <c>approvals_pending</c> and who must agree, <c>build_missing</c>, <c>invariant_failed: I3</c>… Empty once
    /// Apply (or Ship) would be accepted, and for an applied or closed Change.
    /// </summary>
    [JsonPropertyName("blockers")]
    public required IReadOnlyList<string> Blockers { get; init; }

    /// <summary>The <c>build</c> property.</summary>
    [JsonPropertyName("build")]
    public BuildView? Build { get; init; }

    /// <summary>The <c>can_approve</c> property.</summary>
    [JsonPropertyName("can_approve")]
    public required IReadOnlyList<Approvable> CanApprove { get; init; }

    /// <summary>
    /// What the Change itself holds for Apply to be offered: its Plan, its Spec and its invariants
    /// (the approvals among them), whatever its Build.
    /// </summary>
    [JsonPropertyName("can_merge")]
    public required bool CanMerge { get; init; }

    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public required Change Change { get; init; }

    /// <summary>
    /// The Change's code fingerprint (ADR-0060 D13.4), part of what a rule approval binds to; <c>None</c>
    /// once the Change is applied or closed.
    /// </summary>
    [JsonPropertyName("code_fingerprint")]
    public string? CodeFingerprint { get; init; }

    /// <summary>
    /// What the Change adds, modifies and removes in the Spec, by item.
    /// </summary>
    [JsonPropertyName("deltas")]
    public required IReadOnlyList<ItemDelta> Deltas { get; init; }

    /// <summary>
    /// What happened to the Change, the oldest first (its activity, read-only): who did what, the
    /// platform's steps and the AI's on behalf of a person.
    /// </summary>
    [JsonPropertyName("events")]
    public required IReadOnlyList<ChangeEventView> Events { get; init; }

    /// <summary>
    /// The Spec files at the head of the branch.
    /// </summary>
    [JsonPropertyName("files")]
    public required IReadOnlyList<SpecFile> Files { get; init; }

    /// <summary>
    /// Everything wrong in the Spec files of the branch.
    /// </summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>The <c>live_in</c> property.</summary>
    [JsonPropertyName("live_in")]
    public ReleaseRef? LiveIn { get; init; }

    /// <summary>The <c>next</c> property.</summary>
    [JsonPropertyName("next")]
    public required YggNextAction Next { get; init; }

    /// <summary>The <c>plan</c> property.</summary>
    [JsonPropertyName("plan")]
    public PlanView? Plan { get; init; }

    /// <summary>
    /// The forge's page for the Change.
    /// </summary>
    [JsonPropertyName("pr_url")]
    public string? PrUrl { get; init; }

    /// <summary>The <c>preview</c> property.</summary>
    [JsonPropertyName("preview")]
    public PreviewView? Preview { get; init; }

    /// <summary>The <c>proposal</c> property.</summary>
    [JsonPropertyName("proposal")]
    public ProposalView? Proposal { get; init; }

    /// <summary>The <c>release</c> property.</summary>
    [JsonPropertyName("release")]
    public ReleaseSummary? Release { get; init; }

    /// <summary>
    /// The Builder's runs, the newest first.
    /// </summary>
    [JsonPropertyName("runs")]
    public required IReadOnlyList<RunView> Runs { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required PlanScope Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChangeView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Also, other.Also)
        && global::Hyperfluid.Equality.Equal(Apply, other.Apply)
        && global::Hyperfluid.Equality.Equal(Approvals, other.Approvals)
        && global::Hyperfluid.Equality.Equal(Behind, other.Behind)
        && global::Hyperfluid.Equality.Equal(Blockers, other.Blockers)
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(CanApprove, other.CanApprove)
        && global::Hyperfluid.Equality.Equal(CanMerge, other.CanMerge)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(CodeFingerprint, other.CodeFingerprint)
        && global::Hyperfluid.Equality.Equal(Deltas, other.Deltas)
        && global::Hyperfluid.Equality.Equal(Events, other.Events)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(LiveIn, other.LiveIn)
        && global::Hyperfluid.Equality.Equal(Next, other.Next)
        && global::Hyperfluid.Equality.Equal(Plan, other.Plan)
        && global::Hyperfluid.Equality.Equal(PrUrl, other.PrUrl)
        && global::Hyperfluid.Equality.Equal(Preview, other.Preview)
        && global::Hyperfluid.Equality.Equal(Proposal, other.Proposal)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(Runs, other.Runs)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Also));
        hash.Add(global::Hyperfluid.Equality.Hash(Apply));
        hash.Add(global::Hyperfluid.Equality.Hash(Approvals));
        hash.Add(global::Hyperfluid.Equality.Hash(Behind));
        hash.Add(global::Hyperfluid.Equality.Hash(Blockers));
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(CanApprove));
        hash.Add(global::Hyperfluid.Equality.Hash(CanMerge));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(CodeFingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(Deltas));
        hash.Add(global::Hyperfluid.Equality.Hash(Events));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(LiveIn));
        hash.Add(global::Hyperfluid.Equality.Hash(Next));
        hash.Add(global::Hyperfluid.Equality.Hash(Plan));
        hash.Add(global::Hyperfluid.Equality.Hash(PrUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Preview));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposal));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(Runs));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
