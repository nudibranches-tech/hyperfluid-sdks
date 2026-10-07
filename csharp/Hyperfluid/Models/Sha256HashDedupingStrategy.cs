// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>Sha256HashDedupingStrategy</c> object.</summary>
public sealed partial record Sha256HashDedupingStrategy
{
    /// <summary>
    /// Whether to flatten directory structure (true) or preserve it (false)
    /// </summary>
    [JsonPropertyName("flatten")]
    public required bool Flatten { get; init; }

    /// <summary>
    /// Number of characters from SHA256 hash to use as suffix
    /// </summary>
    [JsonPropertyName("length")]
    public required long Length { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Sha256HashDedupingStrategy? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Flatten, other.Flatten)
        && global::Hyperfluid.Equality.Equal(Length, other.Length)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Flatten));
        hash.Add(global::Hyperfluid.Equality.Hash(Length));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
