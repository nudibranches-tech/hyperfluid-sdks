// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TouchedItem</c> object.</summary>
public sealed partial record TouchedItem
{
    /// <summary>The <c>hash_after</c> property.</summary>
    [JsonPropertyName("hash_after")]
    public string? HashAfter { get; init; }

    /// <summary>The <c>hash_before</c> property.</summary>
    [JsonPropertyName("hash_before")]
    public string? HashBefore { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required DeltaOp Op { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TouchedItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(HashAfter, other.HashAfter)
        && global::Hyperfluid.Equality.Equal(HashBefore, other.HashBefore)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(HashAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(HashBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
