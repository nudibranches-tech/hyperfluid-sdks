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
/// A key, a value or a header value, decoded.
/// </summary>
public sealed partial record KafkaPayload
{
    /// <summary>The <c>encoding</c> property.</summary>
    [JsonPropertyName("encoding")]
    public required KafkaPayloadEncoding Encoding { get; init; }

    /// <summary>
    /// For <c>json</c>, <c>avro</c>, <c>protobuf</c> and <c>json_schema</c>.
    /// </summary>
    [JsonPropertyName("json")]
    public IReadOnlyDictionary<string, JsonNode>? Json { get; init; }

    /// <summary>
    /// The registry schema id of a registry-framed payload.
    /// </summary>
    [JsonPropertyName("schema_id")]
    public int? SchemaId { get; init; }

    /// <summary>
    /// The size of the raw payload.
    /// </summary>
    [JsonPropertyName("size_bytes")]
    public required int SizeBytes { get; init; }

    /// <summary>
    /// For <c>utf8</c>, and the base64 text for <c>base64</c>.
    /// </summary>
    [JsonPropertyName("text")]
    public string? Text { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaPayload? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Encoding, other.Encoding)
        && global::Hyperfluid.Equality.Equal(Json, other.Json)
        && global::Hyperfluid.Equality.Equal(SchemaId, other.SchemaId)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Encoding));
        hash.Add(global::Hyperfluid.Equality.Hash(Json));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaId));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
