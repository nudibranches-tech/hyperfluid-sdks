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
/// Access was changed outside an access request:
/// one record per change, whether or not it stepped around a two-approver rule
/// (<c>DirectAccessChangeBypassedRuleLog</c> says that). Grants, revocations, role
/// bindings, group members, role edits, invitation roles, attribute writes and
/// guardrail removals all land here, so a change made without a request leaves
/// the same kind of evidence as one made with it.
/// </summary>
public sealed partial record DirectAccessChangedLog
{
    /// <summary>
    /// <c>user:&lt;id&gt;</c> or <c>service_account:&lt;id&gt;</c>; absent for a change of the platform.
    /// </summary>
    [JsonPropertyName("actor")]
    public string? Actor { get; init; }

    /// <summary>
    /// For <c>attribute_set</c>: the attribute that was written, or <c>*</c> for a whole set.
    /// </summary>
    [JsonPropertyName("attribute_key")]
    public string? AttributeKey { get; init; }

    /// <summary>
    /// What changed: <c>grant</c>, <c>revoke</c>, <c>role_bind</c>, <c>role_unbind</c>, <c>member_add</c>,
    /// <c>member_remove</c>, <c>org_member_remove</c>, <c>role_widen</c>, <c>role_narrow</c>,
    /// <c>org_role_assign</c>, <c>invitation_role</c>, <c>deny_lifted</c>, <c>attribute_set</c> or
    /// <c>guardrail_removed</c>.
    /// </summary>
    [JsonPropertyName("change")]
    public required string Change { get; init; }

    /// <summary>
    /// <c>allow</c> or <c>deny</c>.
    /// </summary>
    [JsonPropertyName("effect")]
    public string? Effect { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>The <c>grant_id</c> property.</summary>
    [JsonPropertyName("grant_id")]
    public Guid? GrantId { get; init; }

    /// <summary>The <c>group_id</c> property.</summary>
    [JsonPropertyName("group_id")]
    public Guid? GroupId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>permission_id</c> property.</summary>
    [JsonPropertyName("permission_id")]
    public Guid? PermissionId { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public Guid? RoleId { get; init; }

    /// <summary>
    /// The change passed a two-approver rule nobody could satisfy.
    /// </summary>
    [JsonPropertyName("rule_unsatisfiable")]
    public bool? RuleUnsatisfiable { get; init; }

    /// <summary>The <c>scope_path</c> property.</summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The <c>target_principal_id</c> property.</summary>
    [JsonPropertyName("target_principal_id")]
    public Guid? TargetPrincipalId { get; init; }

    /// <summary>The <c>target_principal_type</c> property.</summary>
    [JsonPropertyName("target_principal_type")]
    public string? TargetPrincipalType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DirectAccessChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(AttributeKey, other.AttributeKey)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(GroupId, other.GroupId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PermissionId, other.PermissionId)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(RuleUnsatisfiable, other.RuleUnsatisfiable)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(TargetPrincipalId, other.TargetPrincipalId)
        && global::Hyperfluid.Equality.Equal(TargetPrincipalType, other.TargetPrincipalType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(AttributeKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleUnsatisfiable));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
