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
/// <c>POST changes/{change_id}/ship</c>: how far Ship took the Change, and what stopped it.
/// </summary>
public sealed partial record ShipResult
{
    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public required ChangeView Change { get; init; }

    /// <summary>The <c>reached</c> property.</summary>
    [JsonPropertyName("reached")]
    public required NextStep Reached { get; init; }

    /// <summary>The <c>stopped_by</c> property.</summary>
    [JsonPropertyName("stopped_by")]
    public Blocker? StoppedBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ShipResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(Reached, other.Reached)
        && global::Hyperfluid.Equality.Equal(StoppedBy, other.StoppedBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(Reached));
        hash.Add(global::Hyperfluid.Equality.Hash(StoppedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
