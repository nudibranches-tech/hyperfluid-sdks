// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrgResourcesResponse</c> object.</summary>
public sealed partial record OrgResourcesResponse
{
    /// <summary>The <c>items</c> property.</summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<ResourceItem> Items { get; init; }

    /// <summary>
    /// The kinds the caller may see some of, whatever the filters: the
    /// products the organization has and the caller's list pages would show.
    /// </summary>
    [JsonPropertyName("kinds")]
    public required IReadOnlyList<InventoryKind> Kinds { get; init; }

    /// <summary>The <c>page</c> property.</summary>
    [JsonPropertyName("page")]
    public required long Page { get; init; }

    /// <summary>The <c>per_page</c> property.</summary>
    [JsonPropertyName("per_page")]
    public required long PerPage { get; init; }

    /// <summary>The <c>total</c> property.</summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgResourcesResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(Kinds, other.Kinds)
        && global::Hyperfluid.Equality.Equal(Page, other.Page)
        && global::Hyperfluid.Equality.Equal(PerPage, other.PerPage)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(Kinds));
        hash.Add(global::Hyperfluid.Equality.Hash(Page));
        hash.Add(global::Hyperfluid.Equality.Hash(PerPage));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
