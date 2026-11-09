// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RuleMatch</c> object.</summary>
public sealed partial record RuleMatch
{
    /// <summary>The <c>cvss_max</c> property.</summary>
    [JsonPropertyName("cvss_max")]
    public double? CvssMax { get; init; }

    /// <summary>The <c>match_count</c> property.</summary>
    [JsonPropertyName("match_count")]
    public required int MatchCount { get; init; }

    /// <summary>
    /// The most severe matched findings, highest CVSS first.
    /// </summary>
    [JsonPropertyName("sample")]
    public required IReadOnlyList<MatchedFinding> Sample { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RuleMatch? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CvssMax, other.CvssMax)
        && global::Hyperfluid.Equality.Equal(MatchCount, other.MatchCount)
        && global::Hyperfluid.Equality.Equal(Sample, other.Sample)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CvssMax));
        hash.Add(global::Hyperfluid.Equality.Hash(MatchCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Sample));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
