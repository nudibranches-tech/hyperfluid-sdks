// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DataDockSearchResponse</c> object.</summary>
public sealed partial record DataDockSearchResponse
{
    /// <summary>
    /// Whether the full-text half of the search ran. When false, the results
    /// come from the vector half alone. Absent when the search backend is a
    /// version that does not report it.
    /// </summary>
    [JsonPropertyName("fts_succeeded")]
    public bool? FtsSucceeded { get; init; }

    /// <summary>The <c>results</c> property.</summary>
    [JsonPropertyName("results")]
    public required IReadOnlyList<DataDockSearchResultItem> Results { get; init; }

    /// <summary>The <c>took_ms</c> property.</summary>
    [JsonPropertyName("took_ms")]
    public required long TookMs { get; init; }

    /// <summary>The <c>total</c> property.</summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>
    /// Whether the query was matched on its spelling (character n-grams) instead
    /// of its meaning, because no embedding model is configured. Absent when the
    /// search backend is a version that does not report it.
    /// </summary>
    [JsonPropertyName("vector_fallback")]
    public bool? VectorFallback { get; init; }

    /// <summary>
    /// Whether the vector half of the search ran. When false, the results come
    /// from the full-text half alone: nothing was matched by meaning. Absent
    /// when the search backend is a version that does not report it.
    /// </summary>
    [JsonPropertyName("vector_succeeded")]
    public bool? VectorSucceeded { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockSearchResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FtsSucceeded, other.FtsSucceeded)
        && global::Hyperfluid.Equality.Equal(Results, other.Results)
        && global::Hyperfluid.Equality.Equal(TookMs, other.TookMs)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(VectorFallback, other.VectorFallback)
        && global::Hyperfluid.Equality.Equal(VectorSucceeded, other.VectorSucceeded)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FtsSucceeded));
        hash.Add(global::Hyperfluid.Equality.Hash(Results));
        hash.Add(global::Hyperfluid.Equality.Hash(TookMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(VectorFallback));
        hash.Add(global::Hyperfluid.Equality.Hash(VectorSucceeded));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
