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
/// Curated request: the Bifrost hybrid-search knobs (fusion strategy,
/// per-leg candidate limits, precomputed vectors, column weights) stay behind
/// server-side defaults; callers say what to search, where, and how much.
/// </summary>
public sealed partial record DataDockSearchRequest
{
    /// <summary>
    /// Catalog containing the table.
    /// </summary>
    [JsonPropertyName("catalog")]
    public required string Catalog { get; init; }

    /// <summary>
    /// Text columns the index is built over.
    /// </summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<string> Columns { get; init; }

    /// <summary>
    /// Final number of results (default 20, max 100).
    /// </summary>
    [JsonPropertyName("limit")]
    public int? Limit { get; init; }

    /// <summary>
    /// Optional byte budget for the returned records. Whole records are dropped from
    /// the tail of the ranking until the set fits, while <c>total</c> keeps reporting how
    /// many matched — so a caller can tell a bounded set from an exhausted one.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Why a byte budget as well as <c>limit</c>: rows have no fixed size, so a count
    /// cannot express "fit in what I can read". A dozen hits are a few kilobytes on a
    /// corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the
    /// consumer — how much context it has — rather than to the data (#3234).
    /// </para>
    /// <para>
    /// Omit it for the previous behaviour: unbounded, however large the documents are.
    /// </para>
    /// </remarks>
    [JsonPropertyName("max_bytes")]
    public long? MaxBytes { get; init; }

    /// <summary>
    /// Text to search for; used for both keyword (BM25) and semantic legs.
    /// </summary>
    [JsonPropertyName("query")]
    public required string Query { get; init; }

    /// <summary>
    /// Columns each returned record carries; defaults to <c>columns</c>. List what a
    /// reader needs beside the searched text, such as a document name or an id.
    /// A row's <c>rls_labels</c> are never returned (#3788).
    /// </summary>
    [JsonPropertyName("return_columns")]
    public IReadOnlyList<string>? ReturnColumns { get; init; }

    /// <summary>
    /// Schema containing the table.
    /// </summary>
    [JsonPropertyName("schema")]
    public required string Schema { get; init; }

    /// <summary>
    /// Table to search.
    /// </summary>
    [JsonPropertyName("table")]
    public required string Table { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockSearchRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(MaxBytes, other.MaxBytes)
        && global::Hyperfluid.Equality.Equal(Query, other.Query)
        && global::Hyperfluid.Equality.Equal(ReturnColumns, other.ReturnColumns)
        && global::Hyperfluid.Equality.Equal(Schema, other.Schema)
        && global::Hyperfluid.Equality.Equal(Table, other.Table)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Query));
        hash.Add(global::Hyperfluid.Equality.Hash(ReturnColumns));
        hash.Add(global::Hyperfluid.Equality.Hash(Schema));
        hash.Add(global::Hyperfluid.Equality.Hash(Table));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
