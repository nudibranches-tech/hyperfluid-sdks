// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ExecuteRequest</c> object.</summary>
public sealed partial record ExecuteRequest
{
    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>
    /// Rows a <c>SELECT</c> without a <c>LIMIT</c> of its own may return, at least 1.
    /// Omitted, the server default applies. No statement returns more than
    /// 10,000 rows, whatever its limit.
    /// </summary>
    [JsonPropertyName("limit")]
    public long? Limit { get; init; }

    /// <summary>
    /// Id for the run's history entry, chosen by the caller so it can cancel
    /// the run while it executes. Generated server-side when absent.
    /// </summary>
    [JsonPropertyName("query_id")]
    public Guid? QueryId { get; init; }

    /// <summary>
    /// Refuse the statement with a 400 unless it only reads (<c>SELECT</c>, <c>WITH</c>,
    /// <c>VALUES</c>, <c>TABLE</c>, <c>SHOW</c>, <c>DESCRIBE</c>, <c>EXPLAIN</c>). Nothing runs then.
    /// </summary>
    [JsonPropertyName("read_only")]
    public bool? ReadOnly { get; init; }

    /// <summary>The <c>sql</c> property.</summary>
    [JsonPropertyName("sql")]
    public required string Sql { get; init; }

    /// <summary>
    /// Seconds before the statement is cancelled. Must sit inside the range
    /// <c>GET /api/v1/harbors/{harbor_id}/tiny-query/limits</c> returns; omitted,
    /// the server default applies.
    /// </summary>
    [JsonPropertyName("timeout_seconds")]
    public long? TimeoutSeconds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExecuteRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(QueryId, other.QueryId)
        && global::Hyperfluid.Equality.Equal(ReadOnly, other.ReadOnly)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(TimeoutSeconds, other.TimeoutSeconds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(TimeoutSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
