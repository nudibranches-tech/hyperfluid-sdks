// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ResourceOrigin</c> object.</summary>
public sealed partial record ResourceOrigin
{
    /// <summary>The <c>deletion_protected</c> property.</summary>
    [JsonPropertyName("deletion_protected")]
    public required bool DeletionProtected { get; init; }

    /// <summary>
    /// Extensible controller type: app_template, system, airflow, dagster, etc.
    /// </summary>
    [JsonPropertyName("source_type")]
    public required string SourceType { get; init; }

    /// <summary>
    /// Installation name or system component identifier, not a display name.
    /// </summary>
    [JsonPropertyName("value")]
    public required string Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceOrigin? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DeletionProtected, other.DeletionProtected)
        && global::Hyperfluid.Equality.Equal(SourceType, other.SourceType)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DeletionProtected));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
