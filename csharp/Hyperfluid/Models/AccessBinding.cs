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
/// One access binding at a resource scope, for the resource-anchored "Access"
/// view (who can do what *here*). A flattened <c>grants</c> row joined with the
/// principal's display name and the role/permission name, so the UI can list
/// bindings on a resource without N per-principal lookups. Each binding is a
/// <c>grants</c> row, so <c>grant_id</c> is what the delete-grant endpoint revokes.
/// </summary>
public sealed partial record AccessBinding
{
    /// <summary>
    /// <c>"allow"</c> | <c>"deny"</c>.
    /// </summary>
    [JsonPropertyName("effect")]
    public required string Effect { get; init; }

    /// <summary>
    /// When set, the binding is temporary and ends at this instant.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>
    /// The <c>grants</c> row id — pass to the delete-grant endpoint to revoke.
    /// </summary>
    [JsonPropertyName("grant_id")]
    public required Guid GrantId { get; init; }

    /// <summary>
    /// <c>true</c> when the binding is not attached to exactly this resource but
    /// reaches it through inheritance — an org-wide grant, an ancestor folder,
    /// or a covering wildcard. Inherited bindings are read-only on this resource
    /// (managed on the ancestor they are attached to). Only populated by the
    /// inheritance-aware listing; defaults to <c>false</c> for the exact-scope list.
    /// </summary>
    [JsonPropertyName("inherited")]
    public bool? Inherited { get; init; }

    /// <summary>
    /// Set when the binding confers a single permission; <c>permission_key</c> is its
    /// <c>resource:action</c> label.
    /// </summary>
    [JsonPropertyName("permission_id")]
    public Guid? PermissionId { get; init; }

    /// <summary>The <c>permission_key</c> property.</summary>
    [JsonPropertyName("permission_key")]
    public string? PermissionKey { get; init; }

    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public required Guid PrincipalId { get; init; }

    /// <summary>
    /// Human-readable principal: a user's email or a service account's name
    /// (falls back to the id for an orphaned row).
    /// </summary>
    [JsonPropertyName("principal_name")]
    public required string PrincipalName { get; init; }

    /// <summary>
    /// <c>"user"</c> | <c>"service_account"</c>.
    /// </summary>
    [JsonPropertyName("principal_type")]
    public required string PrincipalType { get; init; }

    /// <summary>
    /// Attached-tier anchor: the concrete resource id when bound from the
    /// resource itself (survives a slug rename). <c>None</c> = pattern-tier.
    /// </summary>
    [JsonPropertyName("resource_uuid")]
    public Guid? ResourceUuid { get; init; }

    /// <summary>
    /// Set when the binding confers a whole role bundle; <c>role_name</c> is its label.
    /// </summary>
    [JsonPropertyName("role_id")]
    public Guid? RoleId { get; init; }

    /// <summary>The <c>role_name</c> property.</summary>
    [JsonPropertyName("role_name")]
    public string? RoleName { get; init; }

    /// <summary>
    /// The resource path the binding is scoped to (matches the query <c>scope_path</c>).
    /// </summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>
    /// The access request (ADR-0077) that produced the binding, if any.
    /// </summary>
    [JsonPropertyName("source_request_id")]
    public Guid? SourceRequestId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessBinding? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(GrantId, other.GrantId)
        && global::Hyperfluid.Equality.Equal(Inherited, other.Inherited)
        && global::Hyperfluid.Equality.Equal(PermissionId, other.PermissionId)
        && global::Hyperfluid.Equality.Equal(PermissionKey, other.PermissionKey)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalName, other.PrincipalName)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(ResourceUuid, other.ResourceUuid)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(RoleName, other.RoleName)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(SourceRequestId, other.SourceRequestId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantId));
        hash.Add(global::Hyperfluid.Equality.Hash(Inherited));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionId));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionKey));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleName));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceRequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
