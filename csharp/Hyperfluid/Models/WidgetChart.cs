// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>WidgetChart</c> object.</summary>
public sealed partial record WidgetChart
{
    /// <summary>The <c>chart_type</c> property.</summary>
    [JsonPropertyName("chart_type")]
    public required ChartType ChartType { get; init; }

    /// <summary>The <c>encodings</c> property.</summary>
    [JsonPropertyName("encodings")]
    public ChartEncodings? Encodings { get; init; }

    /// <summary>The <c>options</c> property.</summary>
    [JsonPropertyName("options")]
    public ChartOptions? Options { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WidgetChart? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChartType, other.ChartType)
        && global::Hyperfluid.Equality.Equal(Encodings, other.Encodings)
        && global::Hyperfluid.Equality.Equal(Options, other.Options)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChartType));
        hash.Add(global::Hyperfluid.Equality.Hash(Encodings));
        hash.Add(global::Hyperfluid.Equality.Hash(Options));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
