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
/// The subjects TopicNameStrategy gives a topic: <c>&lt;topic&gt;-key</c> and <c>&lt;topic&gt;-value</c>, each
/// present only when the registry holds it.
/// </summary>
public sealed partial record KafkaTopicSchemasResponse
{
    /// <summary>The <c>key_subject</c> property.</summary>
    [JsonPropertyName("key_subject")]
    public KafkaSchemaSubjectRef? KeySubject { get; init; }

    /// <summary>The <c>value_subject</c> property.</summary>
    [JsonPropertyName("value_subject")]
    public KafkaSchemaSubjectRef? ValueSubject { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaTopicSchemasResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(KeySubject, other.KeySubject)
        && global::Hyperfluid.Equality.Equal(ValueSubject, other.ValueSubject)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(KeySubject));
        hash.Add(global::Hyperfluid.Equality.Hash(ValueSubject));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
