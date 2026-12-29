// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaGrantDto</c> object.</summary>
public sealed partial record KafkaGrantDto
{
    /// <summary>
    /// 1 to 249 characters. A topic name uses the characters Kafka accepts for one.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// At least one operation. <c>write</c> does not imply <c>read</c>; <c>describe</c> is implied by any
    /// other operation on the resource.
    /// </summary>
    [JsonPropertyName("operations")]
    public required IReadOnlyList<KafkaOperationDto> Operations { get; init; }

    /// <summary>The <c>pattern_type</c> property.</summary>
    [JsonPropertyName("pattern_type")]
    public required KafkaPatternTypeDto PatternType { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public required KafkaResourceTypeDto ResourceType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaGrantDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Operations, other.Operations)
        && global::Hyperfluid.Equality.Equal(PatternType, other.PatternType)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Operations));
        hash.Add(global::Hyperfluid.Equality.Hash(PatternType));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
