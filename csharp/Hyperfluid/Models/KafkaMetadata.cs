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
/// Dynamic metadata about the Kafka cluster (stored as JSONB)
/// </summary>
public sealed partial record KafkaMetadata
{
    /// <summary>The <c>cluster_id</c> property.</summary>
    [JsonPropertyName("cluster_id")]
    public string? ClusterId { get; init; }

    /// <summary>The <c>consumer_groups</c> property.</summary>
    [JsonPropertyName("consumer_groups")]
    public IReadOnlyList<KafkaConsumerGroup>? ConsumerGroups { get; init; }

    /// <summary>The <c>topics</c> property.</summary>
    [JsonPropertyName("topics")]
    public IReadOnlyList<KafkaTopicInfo>? Topics { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaMetadata? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClusterId, other.ClusterId)
        && global::Hyperfluid.Equality.Equal(ConsumerGroups, other.ConsumerGroups)
        && global::Hyperfluid.Equality.Equal(Topics, other.Topics)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterId));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerGroups));
        hash.Add(global::Hyperfluid.Equality.Hash(Topics));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
