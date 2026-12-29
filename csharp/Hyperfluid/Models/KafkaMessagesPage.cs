// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaMessagesPage</c> object.</summary>
public sealed partial record KafkaMessagesPage
{
    /// <summary>The <c>messages</c> property.</summary>
    [JsonPropertyName("messages")]
    public required IReadOnlyList<KafkaMessage> Messages { get; init; }

    /// <summary>
    /// Per partition read: where the next read starts.
    /// </summary>
    [JsonPropertyName("next_offsets")]
    public required IReadOnlyDictionary<string, long> NextOffsets { get; init; }

    /// <summary>
    /// A cap or the 10 s read timeout stopped the read before the partitions were exhausted.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaMessagesPage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Messages, other.Messages)
        && global::Hyperfluid.Equality.Equal(NextOffsets, other.NextOffsets)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Messages));
        hash.Add(global::Hyperfluid.Equality.Hash(NextOffsets));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
