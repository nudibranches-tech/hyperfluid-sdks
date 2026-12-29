// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaMessage</c> object.</summary>
public sealed partial record KafkaMessage
{
    /// <summary>The <c>headers</c> property.</summary>
    [JsonPropertyName("headers")]
    public required IReadOnlyList<KafkaHeader> Headers { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required KafkaPayload Key { get; init; }

    /// <summary>The <c>offset</c> property.</summary>
    [JsonPropertyName("offset")]
    public required long Offset { get; init; }

    /// <summary>The <c>partition</c> property.</summary>
    [JsonPropertyName("partition")]
    public required int Partition { get; init; }

    /// <summary>
    /// Milliseconds since the Unix epoch; <c>null</c> when the broker holds none.
    /// </summary>
    [JsonPropertyName("timestamp_ms")]
    public long? TimestampMs { get; init; }

    /// <summary>The <c>timestamp_type</c> property.</summary>
    [JsonPropertyName("timestamp_type")]
    public required KafkaTimestampType TimestampType { get; init; }

    /// <summary>The <c>value</c> property.</summary>
    [JsonPropertyName("value")]
    public required KafkaPayload Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaMessage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Headers, other.Headers)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Offset, other.Offset)
        && global::Hyperfluid.Equality.Equal(Partition, other.Partition)
        && global::Hyperfluid.Equality.Equal(TimestampMs, other.TimestampMs)
        && global::Hyperfluid.Equality.Equal(TimestampType, other.TimestampType)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Headers));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Offset));
        hash.Add(global::Hyperfluid.Equality.Hash(Partition));
        hash.Add(global::Hyperfluid.Equality.Hash(TimestampMs));
        hash.Add(global::Hyperfluid.Equality.Hash(TimestampType));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
