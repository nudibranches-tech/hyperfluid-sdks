// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>NetworkMapResponse</c> object.</summary>
public sealed partial record NetworkMapResponse
{
    /// <summary>The <c>collector</c> property.</summary>
    [JsonPropertyName("collector")]
    public required CollectorStatus Collector { get; init; }

    /// <summary>The <c>edges</c> property.</summary>
    [JsonPropertyName("edges")]
    public required IReadOnlyList<NetworkEdge> Edges { get; init; }

    /// <summary>The <c>nodes</c> property.</summary>
    [JsonPropertyName("nodes")]
    public required IReadOnlyList<NetworkNode> Nodes { get; init; }

    /// <summary>
    /// Edges last seen at or after this instant.
    /// </summary>
    [JsonPropertyName("since")]
    public required DateTimeOffset Since { get; init; }

    /// <summary>
    /// More edges matched than the response carries; narrow the filters.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NetworkMapResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Collector, other.Collector)
        && global::Hyperfluid.Equality.Equal(Edges, other.Edges)
        && global::Hyperfluid.Equality.Equal(Nodes, other.Nodes)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Collector));
        hash.Add(global::Hyperfluid.Equality.Hash(Edges));
        hash.Add(global::Hyperfluid.Equality.Hash(Nodes));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
