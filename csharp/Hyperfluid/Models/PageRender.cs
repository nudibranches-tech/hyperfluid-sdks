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
/// The render of a crawled page: <c>GET …/builds/{build_id}/renders/{screen}/default/{width}.png</c>.
/// </summary>
public sealed partial record PageRender
{
    /// <summary>The <c>build_id</c> property.</summary>
    [JsonPropertyName("build_id")]
    public required Guid BuildId { get; init; }

    /// <summary>The <c>dom_hash</c> property.</summary>
    [JsonPropertyName("dom_hash")]
    public string? DomHash { get; init; }

    /// <summary>
    /// The page's slot in the crawl (<c>p01</c>), the render's screen.
    /// </summary>
    [JsonPropertyName("screen")]
    public required string Screen { get; init; }

    /// <summary>The <c>width</c> property.</summary>
    [JsonPropertyName("width")]
    public required int Width { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PageRender? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BuildId, other.BuildId)
        && global::Hyperfluid.Equality.Equal(DomHash, other.DomHash)
        && global::Hyperfluid.Equality.Equal(Screen, other.Screen)
        && global::Hyperfluid.Equality.Equal(Width, other.Width)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BuildId));
        hash.Add(global::Hyperfluid.Equality.Hash(DomHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Screen));
        hash.Add(global::Hyperfluid.Equality.Hash(Width));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
