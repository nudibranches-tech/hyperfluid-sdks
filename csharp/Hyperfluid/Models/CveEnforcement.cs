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
/// One (workload, rule) violation and what was done about it.
/// </summary>
public sealed partial record CveEnforcement
{
    /// <summary>The <c>actions</c> property.</summary>
    [JsonPropertyName("actions")]
    public required IReadOnlyList<CveAction> Actions { get; init; }

    /// <summary>The <c>alert_level</c> property.</summary>
    [JsonPropertyName("alert_level")]
    public required AlertLevel AlertLevel { get; init; }

    /// <summary>The <c>applied_at</c> property.</summary>
    [JsonPropertyName("applied_at")]
    public DateTimeOffset? AppliedAt { get; init; }

    /// <summary>
    /// <c>organization</c> | <c>platform</c> | <c>unattributed</c>.
    /// </summary>
    [JsonPropertyName("attribution")]
    public required string Attribution { get; init; }

    /// <summary>The <c>enforce_at</c> property.</summary>
    [JsonPropertyName("enforce_at")]
    public DateTimeOffset? EnforceAt { get; init; }

    /// <summary>The <c>first_seen_at</c> property.</summary>
    [JsonPropertyName("first_seen_at")]
    public required DateTimeOffset FirstSeenAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_evaluated_at</c> property.</summary>
    [JsonPropertyName("last_evaluated_at")]
    public required DateTimeOffset LastEvaluatedAt { get; init; }

    /// <summary>The <c>matched</c> property.</summary>
    [JsonPropertyName("matched")]
    public required RuleMatch Matched { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required PolicyMode Mode { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public Guid? OrganizationId { get; init; }

    /// <summary>The <c>quarantine_name</c> property.</summary>
    [JsonPropertyName("quarantine_name")]
    public string? QuarantineName { get; init; }

    /// <summary>The <c>released_at</c> property.</summary>
    [JsonPropertyName("released_at")]
    public DateTimeOffset? ReleasedAt { get; init; }

    /// <summary>The <c>rule_id</c> property.</summary>
    [JsonPropertyName("rule_id")]
    public required string RuleId { get; init; }

    /// <summary>The <c>rule_name</c> property.</summary>
    [JsonPropertyName("rule_name")]
    public required string RuleName { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required EnforcementStatus Status { get; init; }

    /// <summary>The <c>status_message</c> property.</summary>
    [JsonPropertyName("status_message")]
    public string? StatusMessage { get; init; }

    /// <summary>
    /// One line: the matched CVEs and the highest score.
    /// </summary>
    [JsonPropertyName("summary")]
    public required string Summary { get; init; }

    /// <summary>The <c>workload_kind</c> property.</summary>
    [JsonPropertyName("workload_kind")]
    public required string WorkloadKind { get; init; }

    /// <summary>The <c>workload_name</c> property.</summary>
    [JsonPropertyName("workload_name")]
    public required string WorkloadName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CveEnforcement? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actions, other.Actions)
        && global::Hyperfluid.Equality.Equal(AlertLevel, other.AlertLevel)
        && global::Hyperfluid.Equality.Equal(AppliedAt, other.AppliedAt)
        && global::Hyperfluid.Equality.Equal(Attribution, other.Attribution)
        && global::Hyperfluid.Equality.Equal(EnforceAt, other.EnforceAt)
        && global::Hyperfluid.Equality.Equal(FirstSeenAt, other.FirstSeenAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastEvaluatedAt, other.LastEvaluatedAt)
        && global::Hyperfluid.Equality.Equal(Matched, other.Matched)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(QuarantineName, other.QuarantineName)
        && global::Hyperfluid.Equality.Equal(ReleasedAt, other.ReleasedAt)
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(RuleName, other.RuleName)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(StatusMessage, other.StatusMessage)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(WorkloadKind, other.WorkloadKind)
        && global::Hyperfluid.Equality.Equal(WorkloadName, other.WorkloadName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actions));
        hash.Add(global::Hyperfluid.Equality.Hash(AlertLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(AppliedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Attribution));
        hash.Add(global::Hyperfluid.Equality.Hash(EnforceAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSeenAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastEvaluatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Matched));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(QuarantineName));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleasedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleName));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(StatusMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkloadKind));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkloadName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
