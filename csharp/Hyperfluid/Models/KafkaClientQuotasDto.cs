// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaClientQuotasDto</c> object.</summary>
public sealed partial record KafkaClientQuotasDto
{
    /// <summary>
    /// Bytes per second a client may consume.
    /// </summary>
    [JsonPropertyName("consumer_byte_rate")]
    public long? ConsumerByteRate { get; init; }

    /// <summary>
    /// Bytes per second a client may produce.
    /// </summary>
    [JsonPropertyName("producer_byte_rate")]
    public long? ProducerByteRate { get; init; }

    /// <summary>
    /// Share of the broker request handling time, in percent (1 to 1000).
    /// </summary>
    [JsonPropertyName("request_percentage")]
    public int? RequestPercentage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaClientQuotasDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ConsumerByteRate, other.ConsumerByteRate)
        && global::Hyperfluid.Equality.Equal(ProducerByteRate, other.ProducerByteRate)
        && global::Hyperfluid.Equality.Equal(RequestPercentage, other.RequestPercentage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerByteRate));
        hash.Add(global::Hyperfluid.Equality.Hash(ProducerByteRate));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestPercentage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
