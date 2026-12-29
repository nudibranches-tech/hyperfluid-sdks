// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaConsumerGroupOffset</c> object.</summary>
public sealed partial record KafkaConsumerGroupOffset
{
    /// <summary>The <c>committed_offset</c> property.</summary>
    [JsonPropertyName("committed_offset")]
    public long? CommittedOffset { get; init; }

    /// <summary>The <c>end_offset</c> property.</summary>
    [JsonPropertyName("end_offset")]
    public required long EndOffset { get; init; }

    /// <summary>
    /// <c>end_offset - committed_offset</c>, never negative; absent without a commit.
    /// </summary>
    [JsonPropertyName("lag")]
    public long? Lag { get; init; }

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
    public bool Equals(KafkaConsumerGroupOffset? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommittedOffset, other.CommittedOffset)
        && global::Hyperfluid.Equality.Equal(EndOffset, other.EndOffset)
        && global::Hyperfluid.Equality.Equal(Lag, other.Lag)
        && global::Hyperfluid.Equality.Equal(Partition, other.Partition)
        && global::Hyperfluid.Equality.Equal(Topic, other.Topic)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommittedOffset));
        hash.Add(global::Hyperfluid.Equality.Hash(EndOffset));
        hash.Add(global::Hyperfluid.Equality.Hash(Lag));
        hash.Add(global::Hyperfluid.Equality.Hash(Partition));
        hash.Add(global::Hyperfluid.Equality.Hash(Topic));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
