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
/// One change of access made outside a request.
/// </summary>
public sealed partial record DirectAccessChangeResponse
{
    /// <summary>The <c>acknowledgement</c> property.</summary>
    [JsonPropertyName("acknowledgement")]
    public Acknowledgement? Acknowledgement { get; init; }

    /// <summary>The <c>actor</c> property.</summary>
    [JsonPropertyName("actor")]
    public PrincipalRef? Actor { get; init; }

    /// <summary>The <c>actor_unknown</c> property.</summary>
    [JsonPropertyName("actor_unknown")]
    public required bool ActorUnknown { get; init; }

    /// <summary>The <c>attribute_key</c> property.</summary>
    [JsonPropertyName("attribute_key")]
    public string? AttributeKey { get; init; }

    /// <summary>The <c>bypassed_rule</c> property.</summary>
    [JsonPropertyName("bypassed_rule")]
    public ApprovalRuleKey? BypassedRule { get; init; }

    /// <summary>
    /// <c>grant</c>, <c>revoke</c>, <c>role_bind</c>, <c>role_unbind</c>, <c>member_add</c>,
    /// <c>member_remove</c>, <c>org_member_remove</c>, <c>role_widen</c>, <c>role_narrow</c>,
    /// <c>org_role_assign</c>, <c>invitation_role</c>, <c>deny_lifted</c>, <c>attribute_set</c> or
    /// <c>guardrail_removed</c>.
    /// </summary>
    [JsonPropertyName("change")]
    public required string Change { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// <c>allow</c> or <c>deny</c>.
    /// </summary>
    [JsonPropertyName("effect")]
    public string? Effect { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>The <c>group</c> property.</summary>
    [JsonPropertyName("group")]
    public GroupRef? Group { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>permission_key</c> property.</summary>
    [JsonPropertyName("permission_key")]
    public string? PermissionKey { get; init; }

    /// <summary>The <c>role</c> property.</summary>
    [JsonPropertyName("role")]
    public RoleRef? Role { get; init; }

    /// <summary>The <c>scope_path</c> property.</summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public PrincipalRef? Target { get; init; }

    /// <summary>The <c>untrusted_text</c> property.</summary>
    [JsonPropertyName("untrusted_text")]
    public required DirectChangeText UntrustedText { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DirectAccessChangeResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Acknowledgement, other.Acknowledgement)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(ActorUnknown, other.ActorUnknown)
        && global::Hyperfluid.Equality.Equal(AttributeKey, other.AttributeKey)
        && global::Hyperfluid.Equality.Equal(BypassedRule, other.BypassedRule)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Group, other.Group)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(PermissionKey, other.PermissionKey)
        && global::Hyperfluid.Equality.Equal(Role, other.Role)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(UntrustedText, other.UntrustedText)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Acknowledgement));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorUnknown));
        hash.Add(global::Hyperfluid.Equality.Hash(AttributeKey));
        hash.Add(global::Hyperfluid.Equality.Hash(BypassedRule));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Group));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Role));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(UntrustedText));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
