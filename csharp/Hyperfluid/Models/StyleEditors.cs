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
/// The team that edits the Style besides the catalog admins.
/// </summary>
public sealed partial record StyleEditors
{
    /// <summary>The <c>group_id</c> property.</summary>
    [JsonPropertyName("group_id")]
    public Guid? GroupId { get; init; }

    /// <summary>The <c>group_name</c> property.</summary>
    [JsonPropertyName("group_name")]
    public string? GroupName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StyleEditors? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GroupId, other.GroupId)
        && global::Hyperfluid.Equality.Equal(GroupName, other.GroupName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
