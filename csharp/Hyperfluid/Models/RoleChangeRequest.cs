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
/// Permissions added to a custom role (ADR-0077 cycle 2, D-C2-15). Additions
/// only: a role is live, so the keys reach every holder at the moment of apply.
/// </summary>
public sealed partial record RoleChangeRequest
{
    /// <summary>
    /// Catalog keys to add, 1 to 50, each once.
    /// </summary>
    [JsonPropertyName("add_permission_keys")]
    public required IReadOnlyList<string> AddPermissionKeys { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public required Guid RoleId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RoleChangeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AddPermissionKeys, other.AddPermissionKeys)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AddPermissionKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
