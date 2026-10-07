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
/// A single volume-histogram bucket — a line count for one fixed time bucket.
/// Powers the logs explorer's volume-over-time bar chart above the entries
/// (ADR-0020). Unlike the sources facet, the histogram DOES reflect the active
/// search/level/pod/container filters and the query window.
/// </summary>
public sealed partial record HistogramBucketDto
{
    /// <summary>
    /// Number of matching log lines in this bucket.
    /// </summary>
    [JsonPropertyName("count")]
    public required long Count { get; init; }

    /// <summary>
    /// Bucket start (unix epoch seconds).
    /// </summary>
    [JsonPropertyName("ts")]
    public required long Ts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HistogramBucketDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Count, other.Count)
        && global::Hyperfluid.Equality.Equal(Ts, other.Ts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Count));
        hash.Add(global::Hyperfluid.Equality.Hash(Ts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
