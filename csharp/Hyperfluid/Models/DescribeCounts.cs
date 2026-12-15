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
/// How many proposals stand where.
/// </summary>
public sealed partial record DescribeCounts
{
    /// <summary>The <c>dropped</c> property.</summary>
    [JsonPropertyName("dropped")]
    public required int Dropped { get; init; }

    /// <summary>
    /// Proposed, read from files (not the Assistant), and keepable: "Keep all from files (n)".
    /// </summary>
    [JsonPropertyName("from_files")]
    public required int FromFiles { get; init; }

    /// <summary>The <c>kept</c> property.</summary>
    [JsonPropertyName("kept")]
    public required int Kept { get; init; }

    /// <summary>The <c>proposed</c> property.</summary>
    [JsonPropertyName("proposed")]
    public required int Proposed { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DescribeCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Dropped, other.Dropped)
        && global::Hyperfluid.Equality.Equal(FromFiles, other.FromFiles)
        && global::Hyperfluid.Equality.Equal(Kept, other.Kept)
        && global::Hyperfluid.Equality.Equal(Proposed, other.Proposed)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Dropped));
        hash.Add(global::Hyperfluid.Equality.Hash(FromFiles));
        hash.Add(global::Hyperfluid.Equality.Hash(Kept));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposed));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
