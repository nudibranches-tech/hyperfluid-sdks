// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FileImportResult</c> object.</summary>
public sealed partial record FileImportResult
{
    /// <summary>
    /// <c>true</c> if the rows were appended to a table that already existed.
    /// </summary>
    [JsonPropertyName("appended")]
    public required bool Appended { get; init; }

    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<ImportedColumn> Columns { get; init; }

    /// <summary>The <c>format</c> property.</summary>
    [JsonPropertyName("format")]
    public required ImportFileFormat Format { get; init; }

    /// <summary>The <c>rows_imported</c> property.</summary>
    [JsonPropertyName("rows_imported")]
    public required long RowsImported { get; init; }

    /// <summary>
    /// <c>catalog.schema</c> the table lives in.
    /// </summary>
    [JsonPropertyName("schema_full_name")]
    public required string SchemaFullName { get; init; }

    /// <summary>
    /// The sheet imported, for a workbook.
    /// </summary>
    [JsonPropertyName("sheet")]
    public string? Sheet { get; init; }

    /// <summary>The <c>table_name</c> property.</summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileImportResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Appended, other.Appended)
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(RowsImported, other.RowsImported)
        && global::Hyperfluid.Equality.Equal(SchemaFullName, other.SchemaFullName)
        && global::Hyperfluid.Equality.Equal(Sheet, other.Sheet)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Appended));
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(RowsImported));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaFullName));
        hash.Add(global::Hyperfluid.Equality.Hash(Sheet));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
