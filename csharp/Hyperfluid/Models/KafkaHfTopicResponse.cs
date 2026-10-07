// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaHFTopicResponse</c> object.</summary>
public sealed partial record KafkaHfTopicResponse
{
    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public required IReadOnlyDictionary<string, string> Config { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kafka_service_id</c> property.</summary>
    [JsonPropertyName("kafka_service_id")]
    public required Guid KafkaServiceId { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>observed_partitions</c> property.</summary>
    [JsonPropertyName("observed_partitions")]
    public int? ObservedPartitions { get; init; }

    /// <summary>The <c>observed_replicas</c> property.</summary>
    [JsonPropertyName("observed_replicas")]
    public int? ObservedReplicas { get; init; }

    /// <summary>The <c>partitions</c> property.</summary>
    [JsonPropertyName("partitions")]
    public required int Partitions { get; init; }

    /// <summary>The <c>replicas</c> property.</summary>
    [JsonPropertyName("replicas")]
    public int? Replicas { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>topic_id</c> property.</summary>
    [JsonPropertyName("topic_id")]
    public string? TopicId { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaHfTopicResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(KafkaServiceId, other.KafkaServiceId)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ObservedPartitions, other.ObservedPartitions)
        && global::Hyperfluid.Equality.Equal(ObservedReplicas, other.ObservedReplicas)
        && global::Hyperfluid.Equality.Equal(Partitions, other.Partitions)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TopicId, other.TopicId)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(KafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedPartitions));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Partitions));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicId));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
