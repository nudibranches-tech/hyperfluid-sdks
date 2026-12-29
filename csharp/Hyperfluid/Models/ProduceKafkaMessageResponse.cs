// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ProduceKafkaMessageResponse</c> object.</summary>
public sealed partial record ProduceKafkaMessageResponse
{
    /// <summary>The <c>offset</c> property.</summary>
    [JsonPropertyName("offset")]
    public required long Offset { get; init; }

    /// <summary>The <c>partition</c> property.</summary>
    [JsonPropertyName("partition")]
    public required int Partition { get; init; }

    /// <summary>The <c>timestamp_ms</c> property.</summary>
    [JsonPropertyName("timestamp_ms")]
    public required long TimestampMs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProduceKafkaMessageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Offset, other.Offset)
        && global::Hyperfluid.Equality.Equal(Partition, other.Partition)
        && global::Hyperfluid.Equality.Equal(TimestampMs, other.TimestampMs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Offset));
        hash.Add(global::Hyperfluid.Equality.Hash(Partition));
        hash.Add(global::Hyperfluid.Equality.Hash(TimestampMs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
