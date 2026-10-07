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
/// Replace a role's whole permission bundle in one request. The role editor
/// stages adds/removes locally and saves the final set here, so a save is one
/// round-trip + one projection refresh instead of one per toggle.
/// </summary>
public sealed partial record SetRolePermissionsRequestBody
{
    /// <summary>
    /// The complete set of permission ids the role should hold after the save.
    /// </summary>
    [JsonPropertyName("permission_ids")]
    public required IReadOnlyList<Guid> PermissionIds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetRolePermissionsRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PermissionIds, other.PermissionIds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionIds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
