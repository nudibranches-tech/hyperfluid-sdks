// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaConsumerGroupSummary</c> object.</summary>
public sealed partial record KafkaConsumerGroupSummary
{
    /// <summary>The <c>group_id</c> property.</summary>
    [JsonPropertyName("group_id")]
    public required string GroupId { get; init; }

    /// <summary>The <c>members</c> property.</summary>
    [JsonPropertyName("members")]
    public required int Members { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>
    /// The topics the members are assigned.
    /// </summary>
    [JsonPropertyName("topics")]
    public required IReadOnlyList<string> Topics { get; init; }

    /// <summary>
    /// The sum of the lag of the partitions the group has committed, over the topics it is
    /// assigned or has committed on. Absent when it has committed none.
    /// </summary>
    [JsonPropertyName("total_lag")]
    public long? TotalLag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaConsumerGroupSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GroupId, other.GroupId)
        && global::Hyperfluid.Equality.Equal(Members, other.Members)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Topics, other.Topics)
        && global::Hyperfluid.Equality.Equal(TotalLag, other.TotalLag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(Members));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Topics));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalLag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
