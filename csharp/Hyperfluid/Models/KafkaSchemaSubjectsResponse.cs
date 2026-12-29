// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaSchemaSubjectsResponse</c> object.</summary>
public sealed partial record KafkaSchemaSubjectsResponse
{
    /// <summary>The <c>subjects</c> property.</summary>
    [JsonPropertyName("subjects")]
    public required IReadOnlyList<KafkaSchemaSubjectRef> Subjects { get; init; }

    /// <summary>
    /// The registry holds more subjects than one list answers: these are the first ones in
    /// name order.
    /// </summary>
    [JsonPropertyName("truncated")]
    public bool? Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaSchemaSubjectsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Subjects, other.Subjects)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Subjects));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
