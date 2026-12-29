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
/// What the proposal of a rebalance would move.
/// </summary>
public sealed partial record KafkaRebalanceProposalResponse
{
    /// <summary>The <c>data_to_move_mb</c> property.</summary>
    [JsonPropertyName("data_to_move_mb")]
    public required long DataToMoveMb { get; init; }

    /// <summary>The <c>leader_movements</c> property.</summary>
    [JsonPropertyName("leader_movements")]
    public required long LeaderMovements { get; init; }

    /// <summary>The <c>replica_movements</c> property.</summary>
    [JsonPropertyName("replica_movements")]
    public required long ReplicaMovements { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaRebalanceProposalResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataToMoveMb, other.DataToMoveMb)
        && global::Hyperfluid.Equality.Equal(LeaderMovements, other.LeaderMovements)
        && global::Hyperfluid.Equality.Equal(ReplicaMovements, other.ReplicaMovements)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataToMoveMb));
        hash.Add(global::Hyperfluid.Equality.Hash(LeaderMovements));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicaMovements));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
