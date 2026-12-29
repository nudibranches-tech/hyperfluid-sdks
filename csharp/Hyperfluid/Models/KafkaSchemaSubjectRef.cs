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
/// A subject with the facts the list shows: its latest version, language and compatibility.
/// </summary>
public sealed partial record KafkaSchemaSubjectRef
{
    /// <summary>The <c>compatibility</c> property.</summary>
    [JsonPropertyName("compatibility")]
    public required KafkaSchemaCompatibilityLevel Compatibility { get; init; }

    /// <summary>The <c>latest_version</c> property.</summary>
    [JsonPropertyName("latest_version")]
    public required int LatestVersion { get; init; }

    /// <summary>The <c>schema_type</c> property.</summary>
    [JsonPropertyName("schema_type")]
    public required KafkaSchemaType SchemaType { get; init; }

    /// <summary>The <c>subject</c> property.</summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaSchemaSubjectRef? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Compatibility, other.Compatibility)
        && global::Hyperfluid.Equality.Equal(LatestVersion, other.LatestVersion)
        && global::Hyperfluid.Equality.Equal(SchemaType, other.SchemaType)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Compatibility));
        hash.Add(global::Hyperfluid.Equality.Hash(LatestVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaType));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
