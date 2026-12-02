// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionRenderResponse</c> object.</summary>
public sealed partial record HelmConversionRenderResponse
{
    /// <summary>The <c>chart_name</c> property.</summary>
    [JsonPropertyName("chart_name")]
    public required string ChartName { get; init; }

    /// <summary>The <c>chart_version</c> property.</summary>
    [JsonPropertyName("chart_version")]
    public required string ChartVersion { get; init; }

    /// <summary>The <c>objects</c> property.</summary>
    [JsonPropertyName("objects")]
    public required long Objects { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionRenderResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChartName, other.ChartName)
        && global::Hyperfluid.Equality.Equal(ChartVersion, other.ChartVersion)
        && global::Hyperfluid.Equality.Equal(Objects, other.Objects)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChartName));
        hash.Add(global::Hyperfluid.Equality.Hash(ChartVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Objects));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
