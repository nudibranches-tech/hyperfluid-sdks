// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdCounters</c> object.</summary>
public sealed partial record ArgocdCounters
{
    /// <summary>The <c>failing</c> property.</summary>
    [JsonPropertyName("failing")]
    public required int Failing { get; init; }

    /// <summary>The <c>out_of_sync</c> property.</summary>
    [JsonPropertyName("out_of_sync")]
    public required int OutOfSync { get; init; }

    /// <summary>The <c>paused</c> property.</summary>
    [JsonPropertyName("paused")]
    public required int Paused { get; init; }

    /// <summary>The <c>synced</c> property.</summary>
    [JsonPropertyName("synced")]
    public required int Synced { get; init; }

    /// <summary>The <c>total</c> property.</summary>
    [JsonPropertyName("total")]
    public required int Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdCounters? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Failing, other.Failing)
        && global::Hyperfluid.Equality.Equal(OutOfSync, other.OutOfSync)
        && global::Hyperfluid.Equality.Equal(Paused, other.Paused)
        && global::Hyperfluid.Equality.Equal(Synced, other.Synced)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Failing));
        hash.Add(global::Hyperfluid.Equality.Hash(OutOfSync));
        hash.Add(global::Hyperfluid.Equality.Hash(Paused));
        hash.Add(global::Hyperfluid.Equality.Hash(Synced));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
