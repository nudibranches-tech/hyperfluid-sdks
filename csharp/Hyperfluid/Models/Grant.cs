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
/// A persisted authorization grant. Exactly one of <c>role_id</c> / <c>permission_id</c>
/// is set (role-bundle grant vs fine-grained grant). The resource *type* is not
/// stored: it is derived from each permission's family at projection time, so a
/// grant can't drift from the permission it gates.
/// </summary>
public sealed partial record Grant
{
    /// <summary>
    /// Optional principal-attribute condition (JSONB), echoed verbatim.
    /// </summary>
    [JsonPropertyName("condition")]
    public JsonNode? Condition { get; init; }

    /// <summary>
    /// When the row was written.
    /// </summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// Who wrote it: <c>user:&lt;id&gt;</c>, <c>service_account:&lt;id&gt;</c>, <c>request:&lt;id&gt;</c> or
    /// <c>system</c>. <c>None</c> for a row that predates the column.
    /// </summary>
    [JsonPropertyName("created_by")]
    public string? CreatedBy { get; init; }

    /// <summary>
    /// <c>"allow"</c> | <c>"deny"</c>.
    /// </summary>
    [JsonPropertyName("effect")]
    public required string Effect { get; init; }

    /// <summary>
    /// When set, the grant is temporary: every reader ignores it from this
    /// instant on and a job deletes it afterwards. Only a plain, unconditional
    /// allow can expire (<c>grants_expiring_is_plain_allow</c>).
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>permission_id</c> property.</summary>
    [JsonPropertyName("permission_id")]
    public Guid? PermissionId { get; init; }

    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public required Guid PrincipalId { get; init; }

    /// <summary>
    /// <c>"user"</c> | <c>"service_account"</c>.
    /// </summary>
    [JsonPropertyName("principal_type")]
    public required string PrincipalType { get; init; }

    /// <summary>
    /// Two-tier key. <c>Some</c> = ATTACHED tier: bound to one concrete resource by
    /// its immutable DB id, so it survives a slug rename and is cascade-GC'd by
    /// exact uuid match on that resource's delete (and <c>scope_path</c> is that
    /// resource's exact path, never a wildcard). <c>None</c> = PATTERN tier: keyed
    /// only by <c>scope_path</c>. Never enters the OPA projection — GC/identity only.
    /// </summary>
    [JsonPropertyName("resource_uuid")]
    public Guid? ResourceUuid { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public Guid? RoleId { get; init; }

    /// <summary>
    /// A path in the org's resource tree the grant is scoped to: exact, an
    /// ancestor folder (matches descendants), or a <c>*</c>-suffixed wildcard. <c>None</c>
    /// = org-wide. The enforcement key the OPA projection composes into an HRN.
    /// </summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>
    /// The access request (ADR-0077) that produced this grant, if any.
    /// </summary>
    [JsonPropertyName("source_request_id")]
    public Guid? SourceRequestId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Grant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Condition, other.Condition)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PermissionId, other.PermissionId)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(ResourceUuid, other.ResourceUuid)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(SourceRequestId, other.SourceRequestId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Condition));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceRequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
