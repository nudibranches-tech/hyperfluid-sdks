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
/// The body of a dry check: the same shape as a registration.
/// </summary>
public sealed partial record CheckKafkaSchemaCompatibilityRequest
{
    /// <summary>The <c>references</c> property.</summary>
    [JsonPropertyName("references")]
    public IReadOnlyList<KafkaSchemaReference>? References { get; init; }

    /// <summary>The <c>schema</c> property.</summary>
    [JsonPropertyName("schema")]
    public required string Schema { get; init; }

    /// <summary>The <c>schema_type</c> property.</summary>
    [JsonPropertyName("schema_type")]
    public required KafkaSchemaType SchemaType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CheckKafkaSchemaCompatibilityRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(References, other.References)
        && global::Hyperfluid.Equality.Equal(Schema, other.Schema)
        && global::Hyperfluid.Equality.Equal(SchemaType, other.SchemaType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(References));
        hash.Add(global::Hyperfluid.Equality.Hash(Schema));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
