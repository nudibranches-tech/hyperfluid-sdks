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
/// How a tag pattern read the repository's tags.
/// </summary>
public sealed partial record TagReport
{
    /// <summary>
    /// Tags the pattern does not read (at most 50).
    /// </summary>
    [JsonPropertyName("ignored")]
    public required IReadOnlyList<string> Ignored { get; init; }

    /// <summary>The <c>ignored_count</c> property.</summary>
    [JsonPropertyName("ignored_count")]
    public required long IgnoredCount { get; init; }

    /// <summary>
    /// Matching tags, highest version first (at most 50).
    /// </summary>
    [JsonPropertyName("matching")]
    public required IReadOnlyList<MatchingTag> Matching { get; init; }

    /// <summary>The <c>matching_count</c> property.</summary>
    [JsonPropertyName("matching_count")]
    public required long MatchingCount { get; init; }

    /// <summary>
    /// The tag that would be deployed.
    /// </summary>
    [JsonPropertyName("selected")]
    public string? Selected { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TagReport? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Ignored, other.Ignored)
        && global::Hyperfluid.Equality.Equal(IgnoredCount, other.IgnoredCount)
        && global::Hyperfluid.Equality.Equal(Matching, other.Matching)
        && global::Hyperfluid.Equality.Equal(MatchingCount, other.MatchingCount)
        && global::Hyperfluid.Equality.Equal(Selected, other.Selected)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Ignored));
        hash.Add(global::Hyperfluid.Equality.Hash(IgnoredCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Matching));
        hash.Add(global::Hyperfluid.Equality.Hash(MatchingCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Selected));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
