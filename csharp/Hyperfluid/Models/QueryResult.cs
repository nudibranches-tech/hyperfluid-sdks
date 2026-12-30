// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>QueryResult</c> object.</summary>
public sealed partial record QueryResult
{
    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<QueryResultColumn> Columns { get; init; }

    /// <summary>The <c>execution_time_ms</c> property.</summary>
    [JsonPropertyName("execution_time_ms")]
    public required long ExecutionTimeMs { get; init; }

    /// <summary>
    /// Whether the result holds more rows than <c>rows</c> does.
    /// </summary>
    [JsonPropertyName("has_more")]
    public required bool HasMore { get; init; }

    /// <summary>The <c>query_id</c> property.</summary>
    [JsonPropertyName("query_id")]
    public required Guid QueryId { get; init; }

    /// <summary>The <c>rows</c> property.</summary>
    [JsonPropertyName("rows")]
    public required IReadOnlyList<IReadOnlyList<JsonNode>> Rows { get; init; }

    /// <summary>
    /// Rows read from the statement. It is stopped at 10,000 rows, so 10,000
    /// here means that it may have had more.
    /// </summary>
    [JsonPropertyName("total_rows")]
    public required long TotalRows { get; init; }

    /// <summary>The <c>trino_query_id</c> property.</summary>
    [JsonPropertyName("trino_query_id")]
    public string? TrinoQueryId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(QueryResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(ExecutionTimeMs, other.ExecutionTimeMs)
        && global::Hyperfluid.Equality.Equal(HasMore, other.HasMore)
        && global::Hyperfluid.Equality.Equal(QueryId, other.QueryId)
        && global::Hyperfluid.Equality.Equal(Rows, other.Rows)
        && global::Hyperfluid.Equality.Equal(TotalRows, other.TotalRows)
        && global::Hyperfluid.Equality.Equal(TrinoQueryId, other.TrinoQueryId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(ExecutionTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(HasMore));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(Rows));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalRows));
        hash.Add(global::Hyperfluid.Equality.Hash(TrinoQueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
