// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DataDockResourceGroupsResponse</c> object.</summary>
public sealed partial record DataDockResourceGroupsResponse
{
    /// <summary>
    /// Name of the platform-owned group that catches every query no user
    /// selector matched.
    /// </summary>
    /// <remarks>
    /// Surfaced so the console can render it as a fixed, non-removable last
    /// row. A query matching no selector is REFUSED by Trino, not left
    /// ungrouped, so a UI that hides this is a UI in which a user can build a
    /// configuration that rejects traffic without ever seeing why.
    /// </remarks>
    [JsonPropertyName("catch_all_group")]
    public required string CatchAllGroup { get; init; }

    /// <summary>The <c>resource_groups</c> property.</summary>
    [JsonPropertyName("resource_groups")]
    public TrinoResourceGroups? ResourceGroups { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockResourceGroupsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CatchAllGroup, other.CatchAllGroup)
        && global::Hyperfluid.Equality.Equal(ResourceGroups, other.ResourceGroups)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CatchAllGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceGroups));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
