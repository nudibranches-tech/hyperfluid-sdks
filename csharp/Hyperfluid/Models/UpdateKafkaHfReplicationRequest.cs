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
/// A field absent keeps its value; <c>null</c> clears an optional one. The source, the target and
/// the name cannot change.
/// </summary>
public sealed partial record UpdateKafkaHfReplicationRequest
{
    /// <summary>The <c>groups_pattern</c> property.</summary>
    [JsonPropertyName("groups_pattern")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> GroupsPattern { get; init; }

    /// <summary>The <c>replication_factor</c> property.</summary>
    [JsonPropertyName("replication_factor")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> ReplicationFactor { get; init; }

    /// <summary>The <c>sync_group_offsets</c> property.</summary>
    [JsonPropertyName("sync_group_offsets")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> SyncGroupOffsets { get; init; }

    /// <summary>The <c>topics_exclude_pattern</c> property.</summary>
    [JsonPropertyName("topics_exclude_pattern")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> TopicsExcludePattern { get; init; }

    /// <summary>The <c>topics_pattern</c> property.</summary>
    [JsonPropertyName("topics_pattern")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> TopicsPattern { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateKafkaHfReplicationRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GroupsPattern, other.GroupsPattern)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(SyncGroupOffsets, other.SyncGroupOffsets)
        && global::Hyperfluid.Equality.Equal(TopicsExcludePattern, other.TopicsExcludePattern)
        && global::Hyperfluid.Equality.Equal(TopicsPattern, other.TopicsPattern)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GroupsPattern));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncGroupOffsets));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicsExcludePattern));
        hash.Add(global::Hyperfluid.Equality.Hash(TopicsPattern));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
