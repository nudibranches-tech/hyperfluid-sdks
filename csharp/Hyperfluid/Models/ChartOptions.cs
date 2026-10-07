// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ChartOptions</c> object.</summary>
public sealed partial record ChartOptions
{
    /// <summary>The <c>format</c> property.</summary>
    [JsonPropertyName("format")]
    public ValueFormat? Format { get; init; }

    /// <summary>
    /// Show the legend (default true when there is more than one series).
    /// </summary>
    [JsonPropertyName("legend")]
    public bool? Legend { get; init; }

    /// <summary>
    /// Stack the y series instead of grouping them.
    /// </summary>
    [JsonPropertyName("stacked")]
    public bool? Stacked { get; init; }

    /// <summary>
    /// Target line drawn on cartesian charts (issue #2959).
    /// </summary>
    [JsonPropertyName("target")]
    public double? Target { get; init; }

    /// <summary>
    /// Markdown body for a <c>text</c> widget (issue #2959).
    /// </summary>
    [JsonPropertyName("text")]
    public string? Text { get; init; }

    /// <summary>
    /// KPI thresholds for a <c>stat</c> widget, ascending by <c>at</c> (issue #2959).
    /// </summary>
    [JsonPropertyName("thresholds")]
    public IReadOnlyList<KpiThreshold>? Thresholds { get; init; }

    /// <summary>
    /// Unit suffix rendered next to values (e.g. "€", "ms", "%").
    /// </summary>
    [JsonPropertyName("unit")]
    public string? Unit { get; init; }

    /// <summary>
    /// Treat the x column as time (temporal axis formatting).
    /// </summary>
    [JsonPropertyName("x_is_time")]
    public bool? XIsTime { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChartOptions? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(Legend, other.Legend)
        && global::Hyperfluid.Equality.Equal(Stacked, other.Stacked)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(Thresholds, other.Thresholds)
        && global::Hyperfluid.Equality.Equal(Unit, other.Unit)
        && global::Hyperfluid.Equality.Equal(XIsTime, other.XIsTime)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(Legend));
        hash.Add(global::Hyperfluid.Equality.Hash(Stacked));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(Thresholds));
        hash.Add(global::Hyperfluid.Equality.Hash(Unit));
        hash.Add(global::Hyperfluid.Equality.Hash(XIsTime));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
