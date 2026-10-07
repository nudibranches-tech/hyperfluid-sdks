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
/// One Iceberg table, in the data container its catalog belongs to.
/// </summary>
public sealed partial record PipelineFieldReferenceTableVariant
{
    /// <summary>The <c>data_container_id</c> property.</summary>
    [JsonPropertyName("data_container_id")]
    public required Guid DataContainerId { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "table";

    /// <summary>The <c>schema</c> property.</summary>
    [JsonPropertyName("schema")]
    public required string Schema { get; init; }

    /// <summary>The <c>table</c> property.</summary>
    [JsonPropertyName("table")]
    public required string Table { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineFieldReferenceTableVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataContainerId, other.DataContainerId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Schema, other.Schema)
        && global::Hyperfluid.Equality.Equal(Table, other.Table)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Schema));
        hash.Add(global::Hyperfluid.Equality.Hash(Table));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
