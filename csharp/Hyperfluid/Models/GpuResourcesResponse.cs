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
/// Cluster GPU inventory + allocation for the AI Gateway Resources tab.
/// </summary>
public sealed partial record GpuResourcesResponse
{
    /// <summary>
    /// Per-node inventory + allocation, one entry per <c>GpuNode</c> CR.
    /// </summary>
    [JsonPropertyName("nodes")]
    public required IReadOnlyList<GpuNodeView> Nodes { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public required GpuFleetSummary Summary { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GpuResourcesResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Nodes, other.Nodes)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Nodes));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
