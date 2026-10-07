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
/// One table of the catalog as seen by the curation page: present in the
/// introspected Trino metadata, flagged with its current Bifrost visibility.
/// </summary>
public sealed partial record CatalogExposureTableEntry
{
    /// <summary>The <c>column_count</c> property.</summary>
    [JsonPropertyName("column_count")]
    public required int ColumnCount { get; init; }

    /// <summary>The <c>exposed</c> property.</summary>
    [JsonPropertyName("exposed")]
    public required bool Exposed { get; init; }

    /// <summary>The <c>schema_name</c> property.</summary>
    [JsonPropertyName("schema_name")]
    public required string SchemaName { get; init; }

    /// <summary>The <c>table_name</c> property.</summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogExposureTableEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ColumnCount, other.ColumnCount)
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(SchemaName, other.SchemaName)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ColumnCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
