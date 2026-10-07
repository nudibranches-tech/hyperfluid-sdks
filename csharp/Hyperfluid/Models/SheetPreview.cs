// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SheetPreview</c> object.</summary>
public sealed partial record SheetPreview
{
    /// <summary>
    /// The columns the table would get.
    /// </summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<ImportedColumn> Columns { get; init; }

    /// <summary>
    /// Why this sheet cannot be imported (empty, header row out of range…).
    /// The other fields are empty when set.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// 1-based rows spanned by the sheet: the valid values of <c>header_row</c>.
    /// </summary>
    [JsonPropertyName("first_row")]
    public int? FirstRow { get; init; }

    /// <summary>
    /// 1-based row number of the header, detected or as sent.
    /// </summary>
    [JsonPropertyName("header_row")]
    public int? HeaderRow { get; init; }

    /// <summary>The <c>last_row</c> property.</summary>
    [JsonPropertyName("last_row")]
    public int? LastRow { get; init; }

    /// <summary>
    /// The sheet name; <c>null</c> for a CSV.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// The first data rows, one value per column, as displayed text.
    /// </summary>
    [JsonPropertyName("rows")]
    public required IReadOnlyList<IReadOnlyList<string?>> Rows { get; init; }

    /// <summary>
    /// Data rows in total.
    /// </summary>
    [JsonPropertyName("total_rows")]
    public required long TotalRows { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SheetPreview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(FirstRow, other.FirstRow)
        && global::Hyperfluid.Equality.Equal(HeaderRow, other.HeaderRow)
        && global::Hyperfluid.Equality.Equal(LastRow, other.LastRow)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Rows, other.Rows)
        && global::Hyperfluid.Equality.Equal(TotalRows, other.TotalRows)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstRow));
        hash.Add(global::Hyperfluid.Equality.Hash(HeaderRow));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRow));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Rows));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalRows));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
