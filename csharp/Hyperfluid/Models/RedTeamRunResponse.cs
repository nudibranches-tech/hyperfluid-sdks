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
/// One run, as <c>red_team:read</c> sees it.
/// </summary>
public sealed partial record RedTeamRunResponse
{
    /// <summary>The <c>activity</c> property.</summary>
    [JsonPropertyName("activity")]
    public RedTeamRunActivityResponse? Activity { get; init; }

    /// <summary>The <c>agents_spent</c> property.</summary>
    [JsonPropertyName("agents_spent")]
    public int? AgentsSpent { get; init; }

    /// <summary>The <c>budget_requested</c> property.</summary>
    [JsonPropertyName("budget_requested")]
    public int? BudgetRequested { get; init; }

    /// <summary>The <c>budget_resolved</c> property.</summary>
    [JsonPropertyName("budget_resolved")]
    public int? BudgetResolved { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>deadline_at</c> property.</summary>
    [JsonPropertyName("deadline_at")]
    public required DateTimeOffset DeadlineAt { get; init; }

    /// <summary>The <c>failure_reason</c> property.</summary>
    [JsonPropertyName("failure_reason")]
    public RedTeamRunFailure? FailureReason { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>image_resolved</c> property.</summary>
    [JsonPropertyName("image_resolved")]
    public string? ImageResolved { get; init; }

    /// <summary>The <c>incomplete_reason</c> property.</summary>
    [JsonPropertyName("incomplete_reason")]
    public RedTeamIncompleteReason? IncompleteReason { get; init; }

    /// <summary>The <c>key_revoked</c> property.</summary>
    [JsonPropertyName("key_revoked")]
    public required bool KeyRevoked { get; init; }

    /// <summary>The <c>lineage</c> property.</summary>
    [JsonPropertyName("lineage")]
    public required RedTeamLineage Lineage { get; init; }

    /// <summary>The <c>model_requested</c> property.</summary>
    [JsonPropertyName("model_requested")]
    public string? ModelRequested { get; init; }

    /// <summary>The <c>model_resolved</c> property.</summary>
    [JsonPropertyName("model_resolved")]
    public string? ModelResolved { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>prior_context</c> property.</summary>
    [JsonPropertyName("prior_context")]
    public required RedTeamPriorContext PriorContext { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required RedTeamProfile Profile { get; init; }

    /// <summary>The <c>progress</c> property.</summary>
    [JsonPropertyName("progress")]
    public RedTeamRunProgressResponse? Progress { get; init; }

    /// <summary>
    /// Absent: the repository's tracked ref.
    /// </summary>
    [JsonPropertyName("ref")]
    public string? Ref { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>requested_by</c> property.</summary>
    [JsonPropertyName("requested_by")]
    public required Guid RequestedBy { get; init; }

    /// <summary>The <c>requested_by_kind</c> property.</summary>
    [JsonPropertyName("requested_by_kind")]
    public required RedTeamPrincipalKind RequestedByKind { get; init; }

    /// <summary>The <c>scope_diff_base</c> property.</summary>
    [JsonPropertyName("scope_diff_base")]
    public string? ScopeDiffBase { get; init; }

    /// <summary>
    /// Empty on a re-test: its scope is the file paths of a finding record,
    /// which only <c>red_team:findings_read</c> reads.
    /// </summary>
    [JsonPropertyName("scope_paths")]
    public required IReadOnlyList<string> ScopePaths { get; init; }

    /// <summary>The <c>skill_commit</c> property.</summary>
    [JsonPropertyName("skill_commit")]
    public string? SkillCommit { get; init; }

    /// <summary>The <c>skill_commit_mismatch</c> property.</summary>
    [JsonPropertyName("skill_commit_mismatch")]
    public bool? SkillCommitMismatch { get; init; }

    /// <summary>
    /// The commit the clone step reported (hex).
    /// </summary>
    [JsonPropertyName("source_commit")]
    public string? SourceCommit { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public DateTimeOffset? StartedAt { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required RedTeamRunState Status { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public RedTeamRunSummary? Summary { get; init; }

    /// <summary>The <c>trigger</c> property.</summary>
    [JsonPropertyName("trigger")]
    public required RedTeamRunTrigger Trigger { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamRunResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Activity, other.Activity)
        && global::Hyperfluid.Equality.Equal(AgentsSpent, other.AgentsSpent)
        && global::Hyperfluid.Equality.Equal(BudgetRequested, other.BudgetRequested)
        && global::Hyperfluid.Equality.Equal(BudgetResolved, other.BudgetResolved)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DeadlineAt, other.DeadlineAt)
        && global::Hyperfluid.Equality.Equal(FailureReason, other.FailureReason)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ImageResolved, other.ImageResolved)
        && global::Hyperfluid.Equality.Equal(IncompleteReason, other.IncompleteReason)
        && global::Hyperfluid.Equality.Equal(KeyRevoked, other.KeyRevoked)
        && global::Hyperfluid.Equality.Equal(Lineage, other.Lineage)
        && global::Hyperfluid.Equality.Equal(ModelRequested, other.ModelRequested)
        && global::Hyperfluid.Equality.Equal(ModelResolved, other.ModelResolved)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PriorContext, other.PriorContext)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(Progress, other.Progress)
        && global::Hyperfluid.Equality.Equal(Ref, other.Ref)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(RequestedBy, other.RequestedBy)
        && global::Hyperfluid.Equality.Equal(RequestedByKind, other.RequestedByKind)
        && global::Hyperfluid.Equality.Equal(ScopeDiffBase, other.ScopeDiffBase)
        && global::Hyperfluid.Equality.Equal(ScopePaths, other.ScopePaths)
        && global::Hyperfluid.Equality.Equal(SkillCommit, other.SkillCommit)
        && global::Hyperfluid.Equality.Equal(SkillCommitMismatch, other.SkillCommitMismatch)
        && global::Hyperfluid.Equality.Equal(SourceCommit, other.SourceCommit)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Trigger, other.Trigger)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Activity));
        hash.Add(global::Hyperfluid.Equality.Hash(AgentsSpent));
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetRequested));
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetResolved));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DeadlineAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FailureReason));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageResolved));
        hash.Add(global::Hyperfluid.Equality.Hash(IncompleteReason));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyRevoked));
        hash.Add(global::Hyperfluid.Equality.Hash(Lineage));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelRequested));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelResolved));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PriorContext));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(Progress));
        hash.Add(global::Hyperfluid.Equality.Hash(Ref));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedByKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopeDiffBase));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePaths));
        hash.Add(global::Hyperfluid.Equality.Hash(SkillCommit));
        hash.Add(global::Hyperfluid.Equality.Hash(SkillCommitMismatch));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceCommit));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Trigger));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
