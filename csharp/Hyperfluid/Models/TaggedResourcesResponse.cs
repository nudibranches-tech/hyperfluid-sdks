// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TaggedResourcesResponse</c> object.</summary>
public sealed partial record TaggedResourcesResponse
{
    /// <summary>
    /// The resources, ordered by kind, then id. Fewer than
    /// <c>per_page</c>, or none, does not mean the end: <c>next_cursor</c> does.
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<TaggedResource> Items { get; init; }

    /// <summary>
    /// Pass it back as <c>cursor</c>, with the same tags and kinds, for what
    /// follows. <c>null</c> when nothing does. When present, keep going, even
    /// after an empty page: only a part of the matches was examined.
    /// </summary>
    [JsonPropertyName("next_cursor")]
    public string? NextCursor { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TaggedResourcesResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(NextCursor, other.NextCursor)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(NextCursor));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
