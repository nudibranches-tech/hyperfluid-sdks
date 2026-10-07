// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CloneIcebergTableRequestBody</c> object.</summary>
public sealed partial record CloneIcebergTableRequestBody
{
    /// <summary>The <c>source_schema_name</c> property.</summary>
    [JsonPropertyName("source_schema_name")]
    public required string SourceSchemaName { get; init; }

    /// <summary>The <c>source_table_name</c> property.</summary>
    [JsonPropertyName("source_table_name")]
    public required string SourceTableName { get; init; }

    /// <summary>The <c>target_schema_name</c> property.</summary>
    [JsonPropertyName("target_schema_name")]
    public required string TargetSchemaName { get; init; }

    /// <summary>The <c>target_table_name</c> property.</summary>
    [JsonPropertyName("target_table_name")]
    public required string TargetTableName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CloneIcebergTableRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(SourceSchemaName, other.SourceSchemaName)
        && global::Hyperfluid.Equality.Equal(SourceTableName, other.SourceTableName)
        && global::Hyperfluid.Equality.Equal(TargetSchemaName, other.TargetSchemaName)
        && global::Hyperfluid.Equality.Equal(TargetTableName, other.TargetTableName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(SourceSchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceTableName));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetSchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetTableName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
