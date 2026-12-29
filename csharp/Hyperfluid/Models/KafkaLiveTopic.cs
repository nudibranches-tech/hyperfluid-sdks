// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaLiveTopic</c> object.</summary>
public sealed partial record KafkaLiveTopic
{
    /// <summary>The <c>drift</c> property.</summary>
    [JsonPropertyName("drift")]
    public required KafkaTopicDrift Drift { get; init; }

    /// <summary>The <c>internal</c> property.</summary>
    [JsonPropertyName("internal")]
    public required bool Internal { get; init; }

    /// <summary>The <c>managed</c> property.</summary>
    [JsonPropertyName("managed")]
    public KafkaManagedTopicRef? Managed { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>partitions</c> property.</summary>
    [JsonPropertyName("partitions")]
    public required int Partitions { get; init; }

    /// <summary>The <c>replication_factor</c> property.</summary>
    [JsonPropertyName("replication_factor")]
    public required int ReplicationFactor { get; init; }

    /// <summary>The <c>size_bytes</c> property.</summary>
    [JsonPropertyName("size_bytes")]
    public long? SizeBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaLiveTopic? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Drift, other.Drift)
        && global::Hyperfluid.Equality.Equal(Internal, other.Internal)
        && global::Hyperfluid.Equality.Equal(Managed, other.Managed)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Partitions, other.Partitions)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Drift));
        hash.Add(global::Hyperfluid.Equality.Hash(Internal));
        hash.Add(global::Hyperfluid.Equality.Hash(Managed));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Partitions));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
