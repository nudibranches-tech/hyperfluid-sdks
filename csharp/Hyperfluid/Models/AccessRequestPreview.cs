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
/// What opening a request would do, without opening it.
/// </summary>
public sealed partial record AccessRequestPreview
{
    /// <summary>
    /// The keys you already hold for the scope and the length asked. Absent on
    /// an environment you cannot read.
    /// </summary>
    [JsonPropertyName("already_held")]
    public IReadOnlyList<string>? AlreadyHeld { get; init; }

    /// <summary>The <c>approver_group</c> property.</summary>
    [JsonPropertyName("approver_group")]
    public ApproverGroup? ApproverGroup { get; init; }

    /// <summary>
    /// Who would decide it, by name: only for ordinary access on an
    /// environment (or the whole organization) you can read, when the
    /// organization lets it. Never an address.
    /// </summary>
    [JsonPropertyName("approver_names")]
    public IReadOnlyList<PersonRef>? ApproverNames { get; init; }

    /// <summary>
    /// Members other than you who could approve it: 0, 1, 2, or 3 for "3 or
    /// more". Counted at the chip duration (1, 8, 24, 168 or 720 hours) at or
    /// above the one asked. Absent on an environment you cannot read.
    /// </summary>
    [JsonPropertyName("eligible_approvers")]
    public int? EligibleApprovers { get; init; }

    /// <summary>
    /// When the access would end, for a request with a duration. Absent on an
    /// environment you cannot read.
    /// </summary>
    [JsonPropertyName("grant_ends_at")]
    public DateTimeOffset? GrantEndsAt { get; init; }

    /// <summary>
    /// The permission keys the request would confer.
    /// </summary>
    [JsonPropertyName("keys")]
    public required IReadOnlyList<string> Keys { get; init; }

    /// <summary>
    /// Your own open request that an <c>already_open</c> or <c>different_open</c>
    /// outcome points at.
    /// </summary>
    [JsonPropertyName("open_request_id")]
    public Guid? OpenRequestId { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required PreviewOutcome Outcome { get; init; }

    /// <summary>
    /// The machine-readable reason, for <c>refused</c> and for the outcomes that
    /// stand for an error of <c>create</c>.
    /// </summary>
    [JsonPropertyName("refusal_code")]
    public string? RefusalCode { get; init; }

    /// <summary>
    /// Approvers the request would need.
    /// </summary>
    [JsonPropertyName("required_approvals")]
    public required int RequiredApprovals { get; init; }

    /// <summary>The <c>rule_key</c> property.</summary>
    [JsonPropertyName("rule_key")]
    public required ApprovalRuleKey RuleKey { get; init; }

    /// <summary>
    /// Why the request counts as sensitive: the risks of the keys it asks for.
    /// </summary>
    [JsonPropertyName("sensitive_reasons")]
    public required IReadOnlyList<RiskTag> SensitiveReasons { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestPreview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlreadyHeld, other.AlreadyHeld)
        && global::Hyperfluid.Equality.Equal(ApproverGroup, other.ApproverGroup)
        && global::Hyperfluid.Equality.Equal(ApproverNames, other.ApproverNames)
        && global::Hyperfluid.Equality.Equal(EligibleApprovers, other.EligibleApprovers)
        && global::Hyperfluid.Equality.Equal(GrantEndsAt, other.GrantEndsAt)
        && global::Hyperfluid.Equality.Equal(Keys, other.Keys)
        && global::Hyperfluid.Equality.Equal(OpenRequestId, other.OpenRequestId)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(RefusalCode, other.RefusalCode)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(RuleKey, other.RuleKey)
        && global::Hyperfluid.Equality.Equal(SensitiveReasons, other.SensitiveReasons)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlreadyHeld));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(ApproverNames));
        hash.Add(global::Hyperfluid.Equality.Hash(EligibleApprovers));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantEndsAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Keys));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenRequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(RefusalCode));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleKey));
        hash.Add(global::Hyperfluid.Equality.Hash(SensitiveReasons));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
