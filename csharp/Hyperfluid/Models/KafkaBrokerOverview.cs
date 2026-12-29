// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaBrokerOverview</c> object.</summary>
public sealed partial record KafkaBrokerOverview
{
    /// <summary>The <c>brokers</c> property.</summary>
    [JsonPropertyName("brokers")]
    public required IReadOnlyList<KafkaBrokerNode> Brokers { get; init; }

    /// <summary>The <c>cluster_id</c> property.</summary>
    [JsonPropertyName("cluster_id")]
    public string? ClusterId { get; init; }

    /// <summary>The <c>controller_id</c> property.</summary>
    [JsonPropertyName("controller_id")]
    public int? ControllerId { get; init; }

    /// <summary>The <c>partition_count</c> property.</summary>
    [JsonPropertyName("partition_count")]
    public required long PartitionCount { get; init; }

    /// <summary>The <c>reachability</c> property.</summary>
    [JsonPropertyName("reachability")]
    public required KafkaBrokerReachability Reachability { get; init; }

    /// <summary>
    /// From the broker, or from the console's records when it cannot be reached.
    /// </summary>
    [JsonPropertyName("topic_count")]
    public required long TopicCount { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaBrokerOverview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Brokers, other.Brokers)
        && global::Hyperfluid.Equality.Equal(ClusterId, other.ClusterId)
        && global::Hyperfluid.Equality.Equal(ControllerId, other.ControllerId)
        && global::Hyperfluid.Equality.Equal(PartitionCount, other.PartitionCount)
        && global::Hyperfluid.Equality.Equal(Reachability, other.Reachability)
        && global::Hyperfluid.Equality.Equal(TopicCount, other.TopicCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Brokers));
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterId));
        hash.Add(global::Hyperfluid.Equality.Hash(ControllerId));
        hash.Add(global::Hyperfluid.Equality.Hash(PartitionCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Reachability));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
