// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaTopicInfo</c> object.</summary>
public sealed partial record KafkaTopicInfo
{
    /// <summary>The <c>cleanup_policy</c> property.</summary>
    [JsonPropertyName("cleanup_policy")]
    public string? CleanupPolicy { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>partitions</c> property.</summary>
    [JsonPropertyName("partitions")]
    public required int Partitions { get; init; }

    /// <summary>The <c>replication_factor</c> property.</summary>
    [JsonPropertyName("replication_factor")]
    public required int ReplicationFactor { get; init; }

    /// <summary>The <c>retention_ms</c> property.</summary>
    [JsonPropertyName("retention_ms")]
    public long? RetentionMs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaTopicInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CleanupPolicy, other.CleanupPolicy)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Partitions, other.Partitions)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(RetentionMs, other.RetentionMs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CleanupPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Partitions));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionMs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
