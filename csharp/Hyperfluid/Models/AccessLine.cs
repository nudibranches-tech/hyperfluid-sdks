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
/// One source of a principal's access.
/// </summary>
public sealed partial record AccessLine
{
    /// <summary>
    /// The caller can give this access back (a request wrote it and they hold it).
    /// </summary>
    [JsonPropertyName("can_relinquish")]
    public required bool CanRelinquish { get; init; }

    /// <summary>
    /// The caller can ask for more time on this access.
    /// </summary>
    [JsonPropertyName("can_renew")]
    public required bool CanRenew { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public DateTimeOffset? CreatedAt { get; init; }

    /// <summary>
    /// When the access ends; <c>None</c> lasts until revoked.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>
    /// The grant row; <c>None</c> for an organization role, which is not a grant.
    /// </summary>
    [JsonPropertyName("grant_id")]
    public Guid? GrantId { get; init; }

    /// <summary>The <c>group</c> property.</summary>
    [JsonPropertyName("group")]
    public GroupRef? Group { get; init; }

    /// <summary>The <c>origin</c> property.</summary>
    [JsonPropertyName("origin")]
    public required AccessOrigin Origin { get; init; }

    /// <summary>
    /// The permission key, for a direct grant.
    /// </summary>
    [JsonPropertyName("permission_key")]
    public string? PermissionKey { get; init; }

    /// <summary>The <c>principal</c> property.</summary>
    [JsonPropertyName("principal")]
    public required PrincipalRef Principal { get; init; }

    /// <summary>
    /// The resource a grant is pinned to.
    /// </summary>
    [JsonPropertyName("resource_uuid")]
    public Guid? ResourceUuid { get; init; }

    /// <summary>The <c>role</c> property.</summary>
    [JsonPropertyName("role")]
    public RoleRef? Role { get; init; }

    /// <summary>
    /// <c>None</c> is organization-wide.
    /// </summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The <c>through</c> property.</summary>
    [JsonPropertyName("through")]
    public required AccessThrough Through { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessLine? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanRelinquish, other.CanRelinquish)
        && global::Hyperfluid.Equality.Equal(CanRenew, other.CanRenew)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(Group, other.Group)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(PermissionKey, other.PermissionKey)
        && global::Hyperfluid.Equality.Equal(Principal, other.Principal)
        && global::Hyperfluid.Equality.Equal(ResourceUuid, other.ResourceUuid)
        && global::Hyperfluid.Equality.Equal(Role, other.Role)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(Through, other.Through)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanRelinquish));
        hash.Add(global::Hyperfluid.Equality.Hash(CanRenew));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(Group));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Principal));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(Role));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(Through));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
