// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaConsumerGroupOffsetChange</c> object.</summary>
public sealed partial record KafkaConsumerGroupOffsetChange
{
    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public long? Current { get; init; }

    /// <summary>The <c>new_offset</c> property.</summary>
    [JsonPropertyName("new_offset")]
    public required long NewOffset { get; init; }

    /// <summary>The <c>partition</c> property.</summary>
    [JsonPropertyName("partition")]
    public required int Partition { get; init; }

    /// <summary>The <c>topic</c> property.</summary>
    [JsonPropertyName("topic")]
    public required string Topic { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaConsumerGroupOffsetChange? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(NewOffset, other.NewOffset)
        && global::Hyperfluid.Equality.Equal(Partition, other.Partition)
        && global::Hyperfluid.Equality.Equal(Topic, other.Topic)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(NewOffset));
        hash.Add(global::Hyperfluid.Equality.Hash(Partition));
        hash.Add(global::Hyperfluid.Equality.Hash(Topic));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
