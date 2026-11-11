// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DataDockSearchResultItem</c> object.</summary>
public sealed partial record DataDockSearchResultItem
{
    /// <summary>
    /// The matching record, narrowed to <c>return_columns</c> (<c>columns</c> by default).
    /// </summary>
    [JsonPropertyName("record")]
    public required JsonNode Record { get; init; }

    /// <summary>
    /// Fused relevance score (higher = more relevant).
    /// </summary>
    [JsonPropertyName("score")]
    public required float Score { get; init; }

    /// <summary>
    /// Which search legs contributed (e.g. ["fts", "vector"]).
    /// </summary>
    [JsonPropertyName("sources")]
    public required IReadOnlyList<string> Sources { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockSearchResultItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Record, other.Record)
        && global::Hyperfluid.Equality.Equal(Score, other.Score)
        && global::Hyperfluid.Equality.Equal(Sources, other.Sources)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Record));
        hash.Add(global::Hyperfluid.Equality.Hash(Score));
        hash.Add(global::Hyperfluid.Equality.Hash(Sources));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
