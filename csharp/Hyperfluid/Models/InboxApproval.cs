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
/// The approval a row asks of the caller: one rule the catalog's rules fire on a version in
/// review (or on a release, for its Production pin), at the version of the rule and on the subject
/// the approval binds to.
/// </summary>
public sealed partial record InboxApproval
{
    /// <summary>The <c>approver</c> property.</summary>
    [JsonPropertyName("approver")]
    public required Approver Approver { get; init; }

    /// <summary>The <c>changes</c> property.</summary>
    [JsonPropertyName("changes")]
    public VersionChanges? Changes { get; init; }

    /// <summary>The <c>condition</c> property.</summary>
    [JsonPropertyName("condition")]
    public required YggRuleCondition Condition { get; init; }

    /// <summary>
    /// What the version brings that made the rule fire (the models, the resources...).
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<string> Items { get; init; }

    /// <summary>
    /// The other approvals the same version needs, given separately, met or not. On an
    /// <c>approve_version</c> row, the ones still missing only.
    /// </summary>
    [JsonPropertyName("others")]
    public required IReadOnlyList<GateItem> Others { get; init; }

    /// <summary>
    /// Why the rule asks, as the organization wrote it.
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>rule_id</c> property.</summary>
    [JsonPropertyName("rule_id")]
    public required Guid RuleId { get; init; }

    /// <summary>The <c>rule_version</c> property.</summary>
    [JsonPropertyName("rule_version")]
    public required int RuleVersion { get; init; }

    /// <summary>
    /// What the approval binds to: send it back with the approval or the refusal.
    /// </summary>
    [JsonPropertyName("subject_hash")]
    public required string SubjectHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InboxApproval? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approver, other.Approver)
        && global::Hyperfluid.Equality.Equal(Changes, other.Changes)
        && global::Hyperfluid.Equality.Equal(Condition, other.Condition)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(Others, other.Others)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(RuleVersion, other.RuleVersion)
        && global::Hyperfluid.Equality.Equal(SubjectHash, other.SubjectHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approver));
        hash.Add(global::Hyperfluid.Equality.Hash(Changes));
        hash.Add(global::Hyperfluid.Equality.Hash(Condition));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(Others));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SubjectHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
