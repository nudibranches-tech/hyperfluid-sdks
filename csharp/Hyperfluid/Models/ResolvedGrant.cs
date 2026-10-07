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
/// One fully-resolved effective permission for a principal: a permission the
/// principal can exercise — directly, expanded from a role bundle, or inherited
/// through a group — together with the scope it applies at and its effect. This
/// is the exact projection the OPA enforcement reads, filtered to one subject,
/// so the "resolved access" preview can never drift from what is enforced.
/// </summary>
public sealed partial record ResolvedGrant
{
    /// <summary>
    /// <c>true</c> when the grant carries a principal-attribute condition, so the
    /// effective access is conditional rather than unconditional.
    /// </summary>
    [JsonPropertyName("conditional")]
    public required bool Conditional { get; init; }

    /// <summary>
    /// <c>"allow"</c> | <c>"deny"</c>.
    /// </summary>
    [JsonPropertyName("effect")]
    public required string Effect { get; init; }

    /// <summary>
    /// <c>resource:action</c> permission key.
    /// </summary>
    [JsonPropertyName("permission_key")]
    public required string PermissionKey { get; init; }

    /// <summary>
    /// Scope key within the family (a harbor slug, a folder path, or a <c>*</c>
    /// wildcard); <c>None</c> with <c>resource_type</c> = organization-wide.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public string? ResourceId { get; init; }

    /// <summary>
    /// Resource family the scope targets; <c>None</c> = organization-wide.
    /// </summary>
    [JsonPropertyName("resource_type")]
    public string? ResourceType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResolvedGrant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Conditional, other.Conditional)
        && global::Hyperfluid.Equality.Equal(Effect, other.Effect)
        && global::Hyperfluid.Equality.Equal(PermissionKey, other.PermissionKey)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Conditional));
        hash.Add(global::Hyperfluid.Equality.Hash(Effect));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
