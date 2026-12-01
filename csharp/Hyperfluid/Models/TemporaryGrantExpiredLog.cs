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
/// A temporary grant reached its end and was deleted. Enforcement stopped at
/// <c>expired_at</c> whether or not this record exists: every reader ignores an
/// expired row.
/// </summary>
public sealed partial record TemporaryGrantExpiredLog
{
    /// <summary>The <c>expired_at</c> property.</summary>
    [JsonPropertyName("expired_at")]
    public required DateTimeOffset ExpiredAt { get; init; }

    /// <summary>The <c>grant_id</c> property.</summary>
    [JsonPropertyName("grant_id")]
    public required Guid GrantId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>permission_key</c> property.</summary>
    [JsonPropertyName("permission_key")]
    public string? PermissionKey { get; init; }

    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public required Guid PrincipalId { get; init; }

    /// <summary>The <c>principal_type</c> property.</summary>
    [JsonPropertyName("principal_type")]
    public required string PrincipalType { get; init; }

    /// <summary>
    /// The request that produced the grant, when it still exists.
    /// </summary>
    [JsonPropertyName("request_id")]
    public Guid? RequestId { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public Guid? RoleId { get; init; }

    /// <summary>The <c>scope_path</c> property.</summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TemporaryGrantExpiredLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExpiredAt, other.ExpiredAt)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PermissionKey, other.PermissionKey)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionKey));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
