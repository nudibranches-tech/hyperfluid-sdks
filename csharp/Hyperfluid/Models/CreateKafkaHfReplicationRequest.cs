// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateKafkaHfReplicationRequest</c> object.</summary>
public sealed partial record CreateKafkaHfReplicationRequest
{
    /// <summary>
    /// The consumer groups to replicate, in the grammar of <c>topics_pattern</c>. Absent: none.
    /// </summary>
    [JsonPropertyName("groups_pattern")]
    public string? GroupsPattern { get; init; }

    /// <summary>
    /// A DNS label of at most 63 characters, unique in the environment.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// 1 to 10. Absent: the target's effective replication factor.
    /// </summary>
    [JsonPropertyName("replication_factor")]
    public int? ReplicationFactor { get; init; }

    /// <summary>
    /// The cluster to replicate from: of the same organization, in this environment or
    /// another (then the caller needs <c>kafka_hf_topic:read_messages</c> and
    /// <c>kafka_hf_access:create</c> on it). In <c>grants</c> authorization mode.
    /// </summary>
    [JsonPropertyName("source_kafka_service_id")]
    public required Guid SourceKafkaServiceId { get; init; }

    /// <summary>
    /// Absent: true.
    /// </summary>
    [JsonPropertyName("sync_group_offsets")]
    public bool? SyncGroupOffsets { get; init; }

    /// <summary>
    /// The cluster to replicate into: in this environment, in <c>grants</c> authorization mode.
    /// </summary>
    [JsonPropertyName("target_kafka_service_id")]
    public required Guid TargetKafkaServiceId { get; init; }

    /// <summary>
    /// A regular expression of topics to leave out; the platform's internal topics are always
    /// left out.
    /// </summary>
    [JsonPropertyName("topics_exclude_pattern")]
    public string? TopicsExcludePattern { get; init; }

    /// <summary>
    /// <c>|</c>-separated terms, each a name of letters, digits, <c>.</c>, <c>_</c> and <c>-</c>, optionally
    /// followed by <c>.*</c> (a prefix). Anything else is a 422 <c>KAFKA_REPLICATION_PATTERN_UNSUPPORTED</c>.
    /// </summary>
    [JsonPropertyName("topics_pattern")]
    public required string TopicsPattern { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateKafkaHfReplicationRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GroupsPattern, other.GroupsPattern)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(SourceKafkaServiceId, other.SourceKafkaServiceId)
        && global::Hyperfluid.Equality.Equal(SyncGroupOffsets, other.SyncGroupOffsets)
        && global::Hyperfluid.Equality.Equal(TargetKafkaServiceId, other.TargetKafkaServiceId)
        && global::Hyperfluid.Equality.Equal(TopicsExcludePattern, other.TopicsExcludePattern)
        && global::Hyperfluid.Equality.Equal(TopicsPattern, other.TopicsPattern)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GroupsPattern));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceKafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncGroupOffsets));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetKafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicsExcludePattern));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicsPattern));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
