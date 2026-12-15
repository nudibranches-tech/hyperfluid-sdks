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
/// A rule approval given on a Change (slice S7): the rule at its version, on the version's subject.
/// </summary>
public sealed partial record YggApprovalView
{
    /// <summary>The <c>approved_at</c> property.</summary>
    [JsonPropertyName("approved_at")]
    public required DateTimeOffset ApprovedAt { get; init; }

    /// <summary>The <c>approver_id</c> property.</summary>
    [JsonPropertyName("approver_id")]
    public required Guid ApproverId { get; init; }

    /// <summary>The <c>approver_name</c> property.</summary>
    [JsonPropertyName("approver_name")]
    public required string ApproverName { get; init; }

    /// <summary>
    /// The rule is still at that version, the subject is the version's current one, and the
    /// approver is still who the rule names; otherwise the approval is void.
    /// </summary>
    [JsonPropertyName("counts")]
    public required bool Counts { get; init; }

    /// <summary>
    /// Why the rule asks, while the Change still needs it.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>rule_id</c> property.</summary>
    [JsonPropertyName("rule_id")]
    public required Guid RuleId { get; init; }

    /// <summary>The <c>rule_version</c> property.</summary>
    [JsonPropertyName("rule_version")]
    public required int RuleVersion { get; init; }

    /// <summary>The <c>subject_hash</c> property.</summary>
    [JsonPropertyName("subject_hash")]
    public required string SubjectHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(YggApprovalView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApprovedAt, other.ApprovedAt)
        && global::Hyperfluid.Equality.Equal(ApproverId, other.ApproverId)
        && global::Hyperfluid.Equality.Equal(ApproverName, other.ApproverName)
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(RuleVersion, other.RuleVersion)
        && global::Hyperfluid.Equality.Equal(SubjectHash, other.SubjectHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApprovedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverId));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverName));
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SubjectHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
