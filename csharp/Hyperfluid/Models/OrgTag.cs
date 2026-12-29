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
/// One tag of the organization, as the caller may read it.
/// </summary>
public sealed partial record OrgTag
{
    /// <summary>
    /// The part before the first <c>:</c>, when the tag reads as key:value.
    /// </summary>
    [JsonPropertyName("key")]
    public string? Key { get; init; }

    /// <summary>
    /// The same count per kind, in kind order.
    /// </summary>
    [JsonPropertyName("kinds")]
    public required IReadOnlyList<TaggedKindCount> Kinds { get; init; }

    /// <summary>The <c>tag</c> property.</summary>
    [JsonPropertyName("tag")]
    public required string Tag { get; init; }

    /// <summary>
    /// Distinct resources the caller can read that carry it.
    /// </summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>
    /// The part after the first <c>:</c>, when the tag reads as key:value.
    /// </summary>
    [JsonPropertyName("value")]
    public string? Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgTag? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Kinds, other.Kinds)
        && global::Hyperfluid.Equality.Equal(Tag, other.Tag)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Kinds));
        hash.Add(global::Hyperfluid.Equality.Hash(Tag));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
