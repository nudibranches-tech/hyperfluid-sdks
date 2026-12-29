// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaHfReplicationResponse</c> object.</summary>
public sealed partial record KafkaHfReplicationResponse
{
    /// <summary>
    /// The MirrorMaker 2 connectors and their tasks, as the platform last reported them.
    /// </summary>
    [JsonPropertyName("connectors")]
    public required IReadOnlyList<ReplicationConnectorResponse> Connectors { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>groups_pattern</c> property.</summary>
    [JsonPropertyName("groups_pattern")]
    public string? GroupsPattern { get; init; }

    /// <summary>
    /// The environment of the target cluster, where the replication lives.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required KafkaHfReplicationPhase Phase { get; init; }

    /// <summary>
    /// As set; absent means the target's effective replication factor.
    /// </summary>
    [JsonPropertyName("replication_factor")]
    public int? ReplicationFactor { get; init; }

    /// <summary>The <c>source_kafka_service_id</c> property.</summary>
    [JsonPropertyName("source_kafka_service_id")]
    public required Guid SourceKafkaServiceId { get; init; }

    /// <summary>
    /// As set; absent means the group offsets are synchronized.
    /// </summary>
    [JsonPropertyName("sync_group_offsets")]
    public bool? SyncGroupOffsets { get; init; }

    /// <summary>The <c>target_kafka_service_id</c> property.</summary>
    [JsonPropertyName("target_kafka_service_id")]
    public required Guid TargetKafkaServiceId { get; init; }

    /// <summary>The <c>topics_exclude_pattern</c> property.</summary>
    [JsonPropertyName("topics_exclude_pattern")]
    public string? TopicsExcludePattern { get; init; }

    /// <summary>The <c>topics_pattern</c> property.</summary>
    [JsonPropertyName("topics_pattern")]
    public required string TopicsPattern { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaHfReplicationResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Connectors, other.Connectors)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(GroupsPattern, other.GroupsPattern)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(SourceKafkaServiceId, other.SourceKafkaServiceId)
        && global::Hyperfluid.Equality.Equal(SyncGroupOffsets, other.SyncGroupOffsets)
        && global::Hyperfluid.Equality.Equal(TargetKafkaServiceId, other.TargetKafkaServiceId)
        && global::Hyperfluid.Equality.Equal(TopicsExcludePattern, other.TopicsExcludePattern)
        && global::Hyperfluid.Equality.Equal(TopicsPattern, other.TopicsPattern)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Connectors));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupsPattern));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceKafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncGroupOffsets));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetKafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicsExcludePattern));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicsPattern));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
