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
/// A comment on a Change: about the whole Change, one layer, or one Spec item.
/// </summary>
public sealed partial record CommentRequest
{
    /// <summary>
    /// 1 to 4000 characters once trimmed.
    /// </summary>
    [JsonPropertyName("body")]
    public required string Body { get; init; }

    /// <summary>
    /// The key of the Spec item it is about (<c>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</c>), when it is about one.
    /// </summary>
    [JsonPropertyName("item")]
    public string? Item { get; init; }

    /// <summary>The <c>layer</c> property.</summary>
    [JsonPropertyName("layer")]
    public Layer? Layer { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CommentRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Body, other.Body)
        && global::Hyperfluid.Equality.Equal(Item, other.Item)
        && global::Hyperfluid.Equality.Equal(Layer, other.Layer)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Body));
        hash.Add(global::Hyperfluid.Equality.Hash(Item));
        hash.Add(global::Hyperfluid.Equality.Hash(Layer));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
