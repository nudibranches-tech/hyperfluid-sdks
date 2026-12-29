// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkJobGraph</c> object.</summary>
public sealed partial record FlinkJobGraph
{
    /// <summary>The <c>edges</c> property.</summary>
    [JsonPropertyName("edges")]
    public required IReadOnlyList<FlinkJobGraphEdge> Edges { get; init; }

    /// <summary>The <c>vertices</c> property.</summary>
    [JsonPropertyName("vertices")]
    public required IReadOnlyList<FlinkJobGraphVertex> Vertices { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkJobGraph? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Edges, other.Edges)
        && global::Hyperfluid.Equality.Equal(Vertices, other.Vertices)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Edges));
        hash.Add(global::Hyperfluid.Equality.Hash(Vertices));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
