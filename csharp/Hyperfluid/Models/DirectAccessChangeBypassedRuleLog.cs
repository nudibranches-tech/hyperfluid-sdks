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
/// Access was granted directly, without a request, where the organization's
/// rule for it requires two approvers. The change stands; this is the record
/// that the rule was stepped around.
/// </summary>
public sealed partial record DirectAccessChangeBypassedRuleLog
{
    /// <summary>
    /// <c>users.id</c> of the person who made the change; absent for a service account.
    /// </summary>
    [JsonPropertyName("actor_user_id")]
    public Guid? ActorUserId { get; init; }

    /// <summary>The <c>grant_id</c> property.</summary>
    [JsonPropertyName("grant_id")]
    public Guid? GrantId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>permission_id</c> property.</summary>
    [JsonPropertyName("permission_id")]
    public Guid? PermissionId { get; init; }

    /// <summary>The <c>required_approvals</c> property.</summary>
    [JsonPropertyName("required_approvals")]
    public required int RequiredApprovals { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public Guid? RoleId { get; init; }

    /// <summary>The <c>rule_key</c> property.</summary>
    [JsonPropertyName("rule_key")]
    public required string RuleKey { get; init; }

    /// <summary>
    /// The change passed because no request for it could ever be decided: the
    /// organization had too few eligible approvers besides the actor. Absent when the organization lets such
    /// changes through and reports them (<c>allow_and_report</c>).
    /// </summary>
    [JsonPropertyName("rule_unsatisfiable")]
    public bool? RuleUnsatisfiable { get; init; }

    /// <summary>The <c>scope_path</c> property.</summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The <c>target_principal_id</c> property.</summary>
    [JsonPropertyName("target_principal_id")]
    public required Guid TargetPrincipalId { get; init; }

    /// <summary>The <c>target_principal_type</c> property.</summary>
    [JsonPropertyName("target_principal_type")]
    public required string TargetPrincipalType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DirectAccessChangeBypassedRuleLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActorUserId, other.ActorUserId)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PermissionId, other.PermissionId)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(RuleKey, other.RuleKey)
        && global::Hyperfluid.Equality.Equal(RuleUnsatisfiable, other.RuleUnsatisfiable)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(TargetPrincipalId, other.TargetPrincipalId)
        && global::Hyperfluid.Equality.Equal(TargetPrincipalType, other.TargetPrincipalType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActorUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleKey));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleUnsatisfiable));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
