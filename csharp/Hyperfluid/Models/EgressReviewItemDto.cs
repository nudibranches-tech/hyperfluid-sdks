// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EgressReviewItemDto</c> object.</summary>
public sealed partial record EgressReviewItemDto
{
    /// <summary>The <c>author_hint</c> property.</summary>
    [JsonPropertyName("author_hint")]
    public string? AuthorHint { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required string HarborId { get; init; }

    /// <summary>The <c>harbor_slug</c> property.</summary>
    [JsonPropertyName("harbor_slug")]
    public required string HarborSlug { get; init; }

    /// <summary>The <c>item</c> property.</summary>
    [JsonPropertyName("item")]
    public required EgressItemDto Item { get; init; }

    /// <summary>The <c>list_name</c> property.</summary>
    [JsonPropertyName("list_name")]
    public required string ListName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EgressReviewItemDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AuthorHint, other.AuthorHint)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(HarborSlug, other.HarborSlug)
        && global::Hyperfluid.Equality.Equal(Item, other.Item)
        && global::Hyperfluid.Equality.Equal(ListName, other.ListName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AuthorHint));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(Item));
        hash.Add(global::Hyperfluid.Equality.Hash(ListName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
