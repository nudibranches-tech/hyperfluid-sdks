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
/// The migration of a cluster's brokers off the legacy <c>brokers</c> node pool.
/// </summary>
public sealed partial record KafkaNodePoolMigrationResponse
{
    /// <summary>
    /// The legacy pool the brokers leave.
    /// </summary>
    [JsonPropertyName("from_pool")]
    public string? FromPool { get; init; }

    /// <summary>
    /// Why the migration failed or was refused, or what the current step waits for.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Step of the migration: <c>requested</c>, <c>pending</c> (the new pool is being created),
    /// <c>newPoolReady</c>, <c>rebalancing</c> (the partitions move), <c>demotingOldPool</c> (the legacy pool
    /// becomes a controller pool), <c>done</c>, or <c>failed</c> (see <c>message</c>).
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>
    /// The pool the brokers move to.
    /// </summary>
    [JsonPropertyName("to_pool")]
    public string? ToPool { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaNodePoolMigrationResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FromPool, other.FromPool)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ToPool, other.ToPool)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FromPool));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ToPool));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
