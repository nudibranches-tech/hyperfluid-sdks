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
/// What the Assistant is told about a file: never the file itself.
/// </summary>
public sealed partial record FileSummary
{
    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<FileColumn> Columns { get; init; }

    /// <summary>The <c>file_name</c> property.</summary>
    [JsonPropertyName("file_name")]
    public required string FileName { get; init; }

    /// <summary>The <c>format</c> property.</summary>
    [JsonPropertyName("format")]
    public required IntakeFormat Format { get; init; }

    /// <summary>
    /// Columns left out of <c>columns</c> (a sheet wider than [<c>COLUMNS_MAX</c>]).
    /// </summary>
    [JsonPropertyName("more_columns")]
    public int? MoreColumns { get; init; }

    /// <summary>
    /// Data rows, header excluded.
    /// </summary>
    [JsonPropertyName("row_count")]
    public required long RowCount { get; init; }

    /// <summary>
    /// The first rows, one value per column of <c>columns</c> (<c>null</c> for an empty cell).
    /// </summary>
    [JsonPropertyName("samples")]
    public required IReadOnlyList<IReadOnlyList<string?>> Samples { get; init; }

    /// <summary>
    /// The worksheet read, for a workbook (its first one).
    /// </summary>
    [JsonPropertyName("sheet")]
    public string? Sheet { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(FileName, other.FileName)
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(MoreColumns, other.MoreColumns)
        && global::Hyperfluid.Equality.Equal(RowCount, other.RowCount)
        && global::Hyperfluid.Equality.Equal(Samples, other.Samples)
        && global::Hyperfluid.Equality.Equal(Sheet, other.Sheet)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(FileName));
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(MoreColumns));
        hash.Add(global::Hyperfluid.Equality.Hash(RowCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Samples));
        hash.Add(global::Hyperfluid.Equality.Hash(Sheet));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
