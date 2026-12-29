// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateKafkaHfAccessRequest</c> object.</summary>
public sealed partial record CreateKafkaHfAccessRequest
{
    /// <summary>
    /// An application client of this Kafka service.
    /// </summary>
    [JsonPropertyName("client_id")]
    public required Guid ClientId { get; init; }

    /// <summary>
    /// Every operation on every non-reserved topic, group and transactional id.
    /// </summary>
    [JsonPropertyName("full_access")]
    public bool? FullAccess { get; init; }

    /// <summary>
    /// Up to 100 grants. Platform-internal topics and groups are refused.
    /// </summary>
    [JsonPropertyName("grants")]
    public IReadOnlyList<KafkaGrantDto>? Grants { get; init; }

    /// <summary>
    /// A DNS label of at most 63 characters that does not start with <c>sys-</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateKafkaHfAccessRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(FullAccess, other.FullAccess)
        && global::Hyperfluid.Equality.Equal(Grants, other.Grants)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(FullAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(Grants));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
