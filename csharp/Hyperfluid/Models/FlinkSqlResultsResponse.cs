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
/// One page of an operation's results.
/// </summary>
public sealed partial record FlinkSqlResultsResponse
{
    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<FlinkSqlColumnDto> Columns { get; init; }

    /// <summary>The <c>end_of_stream</c> property.</summary>
    [JsonPropertyName("end_of_stream")]
    public required bool EndOfStream { get; init; }

    /// <summary>
    /// Pass it as <c>token</c> to fetch the next page; absent when there is no next page.
    /// </summary>
    [JsonPropertyName("next_token")]
    public string? NextToken { get; init; }

    /// <summary>
    /// One array per row, one JSON value per column. At most 1000 rows per operation.
    /// </summary>
    [JsonPropertyName("rows")]
    public required IReadOnlyList<IReadOnlyList<IReadOnlyDictionary<string, JsonNode>>> Rows { get; init; }

    /// <summary>
    /// Rows were dropped to stay within the 1000-row cap. No page follows.
    /// </summary>
    [JsonPropertyName("truncated")]
    public required bool Truncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkSqlResultsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(EndOfStream, other.EndOfStream)
        && global::Hyperfluid.Equality.Equal(NextToken, other.NextToken)
        && global::Hyperfluid.Equality.Equal(Rows, other.Rows)
        && global::Hyperfluid.Equality.Equal(Truncated, other.Truncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(EndOfStream));
        hash.Add(global::Hyperfluid.Equality.Hash(NextToken));
        hash.Add(global::Hyperfluid.Equality.Hash(Rows));
        hash.Add(global::Hyperfluid.Equality.Hash(Truncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
