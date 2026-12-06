// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateGrantRequestBody</c> object.</summary>
public sealed partial record CreateGrantRequestBody
{
    /// <summary>The <c>effect</c> property.</summary>
    [JsonPropertyName("effect")]
    public Effect? Effect { get; init; }

    /// <summary>
    /// When an <c>allow</c> ends. Omit for a grant that lasts until it is revoked.
    /// At most 365 days ahead; a <c>deny</c> cannot expire (<c>GRANT_EXPIRY_INVALID</c>).
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>The <c>permission_id</c> property.</summary>
    [JsonPropertyName("permission_id")]
    public required Guid PermissionId { get; init; }

    /// <summary>
    /// Why access is given, recorded with the change (at most 2000 characters).
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// Optional exact-resource anchor: the immutable DB id of the one resource
    /// this grant targets. Set it (with <c>scope_path</c> = that resource's exact path,
    /// no wildcard) for a grant managed from the resource itself — it then
    /// survives a slug rename and is cascade-removed when the resource is deleted.
    /// Omit for a path/pattern grant.
    /// </summary>
    [JsonPropertyName("resource_uuid")]
    public Guid? ResourceUuid { get; init; }

    /// <summary>
    /// Optional scope: a path in the org resource tree (exact, an ancestor
    /// folder, or a <c>*</c>-suffixed wildcard), interpreted within the permission's
    /// own resource family. Omit (or empty) for an org-wide grant. The resource
    /// *type* is derived from <c>permission_id</c> — never sent — so a grant's type
    /// can't drift from the permission it gates.
    /// </summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateGrantRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(PermissionId, other.PermissionId)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(ResourceUuid, other.ResourceUuid)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
