// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CollectorStatus</c> object.</summary>
public sealed partial record CollectorStatus
{
    /// <summary>The <c>last_success_at</c> property.</summary>
    [JsonPropertyName("last_success_at")]
    public DateTimeOffset? LastSuccessAt { get; init; }

    /// <summary>
    /// Events the relay reported lost in the last pass: the counts are a floor.
    /// </summary>
    [JsonPropertyName("lost_events")]
    public required long LostEvents { get; init; }

    /// <summary>
    /// Edges the last pass could not keep because it reached its bound.
    /// </summary>
    [JsonPropertyName("refused_edges")]
    public required long RefusedEdges { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required CollectorState State { get; init; }

    /// <summary>
    /// Seconds at the start of the last pass's window that a node's Hubble
    /// ring buffer had already overwritten: traffic of those seconds on that
    /// node is missing. Any of these three above 0 means the map may be
    /// incomplete.
    /// </summary>
    [JsonPropertyName("uncovered_secs")]
    public required long UncoveredSecs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CollectorStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(LastSuccessAt, other.LastSuccessAt)
        && global::Hyperfluid.Equality.Equal(LostEvents, other.LostEvents)
        && global::Hyperfluid.Equality.Equal(RefusedEdges, other.RefusedEdges)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(UncoveredSecs, other.UncoveredSecs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LostEvents));
        hash.Add(global::Hyperfluid.Equality.Hash(RefusedEdges));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(UncoveredSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
