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
/// One default of the organization.
/// </summary>
public sealed partial record PlacementDefaultItem
{
    /// <summary>
    /// The group's display name; null for the shared pool or a group that no
    /// longer exists.
    /// </summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// False when the platform's configuration declares it: only the
    /// platform administrator changes it.
    /// </summary>
    [JsonPropertyName("editable")]
    public required bool Editable { get; init; }

    /// <summary>
    /// False when the organization may no longer use the group (revoked,
    /// deleted): the resolver skips it and the next level applies.
    /// </summary>
    [JsonPropertyName("effective")]
    public required bool Effective { get; init; }

    /// <summary>
    /// The group (<c>shared-pool</c> for the shared pool).
    /// </summary>
    [JsonPropertyName("group")]
    public required string Group { get; init; }

    /// <summary>
    /// Harbor id; absent for the organization-level default.
    /// </summary>
    [JsonPropertyName("harbor")]
    public Guid? Harbor { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public required PlacementProduct Product { get; init; }

    /// <summary>The <c>shared_pool</c> property.</summary>
    [JsonPropertyName("shared_pool")]
    public required bool SharedPool { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlacementDefaultItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Editable, other.Editable)
        && global::Hyperfluid.Equality.Equal(Effective, other.Effective)
        && global::Hyperfluid.Equality.Equal(Group, other.Group)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(SharedPool, other.SharedPool)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Editable));
        hash.Add(global::Hyperfluid.Equality.Hash(Effective));
        hash.Add(global::Hyperfluid.Equality.Hash(Group));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(SharedPool));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
