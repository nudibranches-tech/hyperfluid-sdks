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
/// What approving a request would do, and what the viewer needs to know to
/// decide it.
/// </summary>
public sealed partial record AccessRequestImpact
{
    /// <summary>The <c>eligibility_basis</c> property.</summary>
    [JsonPropertyName("eligibility_basis")]
    public EligibilityBasis? EligibilityBasis { get; init; }

    /// <summary>The <c>extension</c> property.</summary>
    [JsonPropertyName("extension")]
    public ExtensionChain? Extension { get; init; }

    /// <summary>The <c>holders_here</c> property.</summary>
    [JsonPropertyName("holders_here")]
    public HoldersSummary? HoldersHere { get; init; }

    /// <summary>
    /// A digest of the request and of everything above that a decision rests
    /// on, as this viewer is shown it. A decider sends it back with the
    /// decision; the decision is refused (<c>IMPACT_CHANGED</c>) when what the
    /// request says or what it would do is no longer what produced it. The
    /// time-relative end of a planned write and the names of the holders are
    /// left out: they move without the request changing.
    /// </summary>
    [JsonPropertyName("impact_hash")]
    public required string ImpactHash { get; init; }

    /// <summary>The <c>keys</c> property.</summary>
    [JsonPropertyName("keys")]
    public required IReadOnlyList<ImpactKey> Keys { get; init; }

    /// <summary>
    /// How many of the viewer's own requests the requester approved in the last
    /// 30 days. Only for a viewer who can decide.
    /// </summary>
    [JsonPropertyName("reciprocity_30d")]
    public int? Reciprocity30d { get; init; }

    /// <summary>
    /// A <c>role_change</c> of a role the requester holds themselves: the change
    /// widens their own access too.
    /// </summary>
    [JsonPropertyName("requester_holds_role")]
    public required bool RequesterHoldsRole { get; init; }

    /// <summary>
    /// The role gained a permission that makes the request sensitive since it
    /// was opened.
    /// </summary>
    [JsonPropertyName("role_grew_since_asked")]
    public required bool RoleGrewSinceAsked { get; init; }

    /// <summary>
    /// The request is for a role: later edits of the role apply to the
    /// requester.
    /// </summary>
    [JsonPropertyName("roles_are_live")]
    public required bool RolesAreLive { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public required RuleSummary Rule { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required ImpactScope Scope { get; init; }

    /// <summary>The <c>service_account</c> property.</summary>
    [JsonPropertyName("service_account")]
    public ServiceAccountImpact? ServiceAccount { get; init; }

    /// <summary>
    /// How recent the decider's login must be for a decision, in seconds
    /// (<c>STEP_UP_REQUIRED</c> otherwise). Absent when the platform asks nothing.
    /// </summary>
    [JsonPropertyName("step_up_max_age_secs")]
    public int? StepUpMaxAgeSecs { get; init; }

    /// <summary>
    /// The risk tags of the keys the requester does not hold yet, counted.
    /// </summary>
    [JsonPropertyName("tag_counts")]
    public required IReadOnlyDictionary<string, int> TagCounts { get; init; }

    /// <summary>The <c>target_today</c> property.</summary>
    [JsonPropertyName("target_today")]
    public TargetSummary? TargetToday { get; init; }

    /// <summary>
    /// Empty once the request is no longer open.
    /// </summary>
    [JsonPropertyName("writes")]
    public required IReadOnlyList<PlannedWrite> Writes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestImpact? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EligibilityBasis, other.EligibilityBasis)
        && global::Hyperfluid.Equality.Equal(Extension, other.Extension)
        && global::Hyperfluid.Equality.Equal(HoldersHere, other.HoldersHere)
        && global::Hyperfluid.Equality.Equal(ImpactHash, other.ImpactHash)
        && global::Hyperfluid.Equality.Equal(Keys, other.Keys)
        && global::Hyperfluid.Equality.Equal(Reciprocity30d, other.Reciprocity30d)
        && global::Hyperfluid.Equality.Equal(RequesterHoldsRole, other.RequesterHoldsRole)
        && global::Hyperfluid.Equality.Equal(RoleGrewSinceAsked, other.RoleGrewSinceAsked)
        && global::Hyperfluid.Equality.Equal(RolesAreLive, other.RolesAreLive)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(ServiceAccount, other.ServiceAccount)
        && global::Hyperfluid.Equality.Equal(StepUpMaxAgeSecs, other.StepUpMaxAgeSecs)
        && global::Hyperfluid.Equality.Equal(TagCounts, other.TagCounts)
        && global::Hyperfluid.Equality.Equal(TargetToday, other.TargetToday)
        && global::Hyperfluid.Equality.Equal(Writes, other.Writes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EligibilityBasis));
        hash.Add(global::Hyperfluid.Equality.Hash(Extension));
        hash.Add(global::Hyperfluid.Equality.Hash(HoldersHere));
        hash.Add(global::Hyperfluid.Equality.Hash(ImpactHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Keys));
        hash.Add(global::Hyperfluid.Equality.Hash(Reciprocity30d));
        hash.Add(global::Hyperfluid.Equality.Hash(RequesterHoldsRole));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleGrewSinceAsked));
        hash.Add(global::Hyperfluid.Equality.Hash(RolesAreLive));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccount));
        hash.Add(global::Hyperfluid.Equality.Hash(StepUpMaxAgeSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(TagCounts));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetToday));
        hash.Add(global::Hyperfluid.Equality.Hash(Writes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
