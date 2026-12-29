// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaSchemaResponse</c> object.</summary>
public sealed partial record KafkaSchemaResponse
{
    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required int Id { get; init; }

    /// <summary>The <c>references</c> property.</summary>
    [JsonPropertyName("references")]
    public required IReadOnlyList<KafkaSchemaReference> References { get; init; }

    /// <summary>The <c>schema</c> property.</summary>
    [JsonPropertyName("schema")]
    public required string Schema { get; init; }

    /// <summary>The <c>schema_type</c> property.</summary>
    [JsonPropertyName("schema_type")]
    public required KafkaSchemaType SchemaType { get; init; }

    /// <summary>The <c>subject</c> property.</summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required int Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaSchemaResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(References, other.References)
        && global::Hyperfluid.Equality.Equal(Schema, other.Schema)
        && global::Hyperfluid.Equality.Equal(SchemaType, other.SchemaType)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(References));
        hash.Add(global::Hyperfluid.Equality.Hash(Schema));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaType));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
