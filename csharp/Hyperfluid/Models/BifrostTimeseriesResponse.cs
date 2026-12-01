// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BifrostTimeseriesResponse</c> object.</summary>
public sealed partial record BifrostTimeseriesResponse
{
    /// <summary>
    /// Seconds one point covers: each <c>ts</c> is the start of a bucket this long.
    /// </summary>
    [JsonPropertyName("bucket_seconds")]
    public required long BucketSeconds { get; init; }

    /// <summary>The <c>end</c> property.</summary>
    [JsonPropertyName("end")]
    public required long End { get; init; }

    /// <summary>The <c>metric</c> property.</summary>
    [JsonPropertyName("metric")]
    public required TimeseriesMetric Metric { get; init; }

    /// <summary>The <c>points</c> property.</summary>
    [JsonPropertyName("points")]
    public required IReadOnlyList<BifrostTimeseriesPointDto> Points { get; init; }

    /// <summary>
    /// The preset read (<c>1h</c>…), or <c>custom</c> for an explicit <c>from</c>/<c>to</c>.
    /// </summary>
    [JsonPropertyName("range")]
    public required string Range { get; init; }

    /// <summary>The <c>start</c> property.</summary>
    [JsonPropertyName("start")]
    public required long Start { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BifrostTimeseriesResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketSeconds, other.BucketSeconds)
        && global::Hyperfluid.Equality.Equal(End, other.End)
        && global::Hyperfluid.Equality.Equal(Metric, other.Metric)
        && global::Hyperfluid.Equality.Equal(Points, other.Points)
        && global::Hyperfluid.Equality.Equal(Range, other.Range)
        && global::Hyperfluid.Equality.Equal(Start, other.Start)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(End));
        hash.Add(global::Hyperfluid.Equality.Hash(Metric));
        hash.Add(global::Hyperfluid.Equality.Hash(Points));
        hash.Add(global::Hyperfluid.Equality.Hash(Range));
        hash.Add(global::Hyperfluid.Equality.Hash(Start));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
