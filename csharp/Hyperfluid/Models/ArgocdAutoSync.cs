// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdAutoSync</c> object.</summary>
public sealed partial record ArgocdAutoSync
{
    /// <summary>The <c>paused</c> property.</summary>
    [JsonPropertyName("paused")]
    public ArgocdPauseInfo? Paused { get; init; }

    /// <summary>The <c>prune</c> property.</summary>
    [JsonPropertyName("prune")]
    public required bool Prune { get; init; }

    /// <summary>The <c>self_heal</c> property.</summary>
    [JsonPropertyName("self_heal")]
    public required bool SelfHeal { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required ArgocdAutoSyncState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdAutoSync? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Paused, other.Paused)
        && global::Hyperfluid.Equality.Equal(Prune, other.Prune)
        && global::Hyperfluid.Equality.Equal(SelfHeal, other.SelfHeal)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Paused));
        hash.Add(global::Hyperfluid.Equality.Hash(Prune));
        hash.Add(global::Hyperfluid.Equality.Hash(SelfHeal));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
