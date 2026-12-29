// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ProduceKafkaMessageRequest</c> object.</summary>
public sealed partial record ProduceKafkaMessageRequest
{
    /// <summary>The <c>headers</c> property.</summary>
    [JsonPropertyName("headers")]
    public IReadOnlyList<KafkaHeaderInput>? Headers { get; init; }

    /// <summary>
    /// Produced as UTF-8.
    /// </summary>
    [JsonPropertyName("key")]
    public string? Key { get; init; }

    /// <summary>
    /// Absent: the broker's partitioner picks.
    /// </summary>
    [JsonPropertyName("partition")]
    public int? Partition { get; init; }

    /// <summary>
    /// At most 1 MiB once decoded.
    /// </summary>
    [JsonPropertyName("value")]
    public required string Value { get; init; }

    /// <summary>The <c>value_encoding</c> property.</summary>
    [JsonPropertyName("value_encoding")]
    public required KafkaValueEncoding ValueEncoding { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProduceKafkaMessageRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Headers, other.Headers)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Partition, other.Partition)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(ValueEncoding, other.ValueEncoding)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Headers));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Partition));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(ValueEncoding));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
