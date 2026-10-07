// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ObservedFlow</c> object.</summary>
public sealed partial record ObservedFlow
{
    /// <summary>The <c>count</c> property.</summary>
    [JsonPropertyName("count")]
    public required long Count { get; init; }

    /// <summary>
    /// <c>true</c> when this flow matches a <c>ServiceLink</c> pair or is intra-
    /// namespace traffic — i.e. it was expected, not just observed.
    /// </summary>
    [JsonPropertyName("declared")]
    public required bool Declared { get; init; }

    /// <summary>The <c>direction</c> property.</summary>
    [JsonPropertyName("direction")]
    public required FlowDirection Direction { get; init; }

    /// <summary>The <c>peer_namespace</c> property.</summary>
    [JsonPropertyName("peer_namespace")]
    public required string PeerNamespace { get; init; }

    /// <summary>The <c>peer_workload</c> property.</summary>
    [JsonPropertyName("peer_workload")]
    public required string PeerWorkload { get; init; }

    /// <summary>The <c>verdict</c> property.</summary>
    [JsonPropertyName("verdict")]
    public required FlowVerdict Verdict { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObservedFlow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Count, other.Count)
        && global::Hyperfluid.Equality.Equal(Declared, other.Declared)
        && global::Hyperfluid.Equality.Equal(Direction, other.Direction)
        && global::Hyperfluid.Equality.Equal(PeerNamespace, other.PeerNamespace)
        && global::Hyperfluid.Equality.Equal(PeerWorkload, other.PeerWorkload)
        && global::Hyperfluid.Equality.Equal(Verdict, other.Verdict)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Count));
        hash.Add(global::Hyperfluid.Equality.Hash(Declared));
        hash.Add(global::Hyperfluid.Equality.Hash(Direction));
        hash.Add(global::Hyperfluid.Equality.Hash(PeerNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(PeerWorkload));
        hash.Add(global::Hyperfluid.Equality.Hash(Verdict));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
