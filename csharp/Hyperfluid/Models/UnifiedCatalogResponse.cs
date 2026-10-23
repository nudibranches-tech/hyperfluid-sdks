// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UnifiedCatalogResponse</c> object.</summary>
public sealed partial record UnifiedCatalogResponse
{
    /// <summary>The <c>by_catalog</c> property.</summary>
    [JsonPropertyName("by_catalog")]
    public required IReadOnlyDictionary<string, IReadOnlyList<string>> ByCatalog { get; init; }

    /// <summary>The <c>by_data_dock</c> property.</summary>
    [JsonPropertyName("by_data_dock")]
    public required IReadOnlyDictionary<string, IReadOnlyList<string>> ByDataDock { get; init; }

    /// <summary>The <c>by_schema</c> property.</summary>
    [JsonPropertyName("by_schema")]
    public required IReadOnlyDictionary<string, IReadOnlyList<string>> BySchema { get; init; }

    /// <summary>The <c>data_dock_counts</c> property.</summary>
    [JsonPropertyName("data_dock_counts")]
    public required IReadOnlyDictionary<string, int> DataDockCounts { get; init; }

    /// <summary>The <c>last_updated</c> property.</summary>
    [JsonPropertyName("last_updated")]
    public required DateTimeOffset LastUpdated { get; init; }

    /// <summary>The <c>search_index</c> property.</summary>
    [JsonPropertyName("search_index")]
    public required IReadOnlyDictionary<string, IReadOnlyList<string>> SearchIndex { get; init; }

    /// <summary>The <c>tables</c> property.</summary>
    [JsonPropertyName("tables")]
    public required IReadOnlyDictionary<string, TableDataProductResponse> Tables { get; init; }

    /// <summary>The <c>total_count</c> property.</summary>
    [JsonPropertyName("total_count")]
    public required int TotalCount { get; init; }

    /// <summary>
    /// Docks left out because their policy engine could not say what the caller may see.
    /// </summary>
    [JsonPropertyName("unavailable_data_docks")]
    public IReadOnlyList<string>? UnavailableDataDocks { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UnifiedCatalogResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ByCatalog, other.ByCatalog)
        && global::Hyperfluid.Equality.Equal(ByDataDock, other.ByDataDock)
        && global::Hyperfluid.Equality.Equal(BySchema, other.BySchema)
        && global::Hyperfluid.Equality.Equal(DataDockCounts, other.DataDockCounts)
        && global::Hyperfluid.Equality.Equal(LastUpdated, other.LastUpdated)
        && global::Hyperfluid.Equality.Equal(SearchIndex, other.SearchIndex)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(TotalCount, other.TotalCount)
        && global::Hyperfluid.Equality.Equal(UnavailableDataDocks, other.UnavailableDataDocks)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ByCatalog));
        hash.Add(global::Hyperfluid.Equality.Hash(ByDataDock));
        hash.Add(global::Hyperfluid.Equality.Hash(BySchema));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockCounts));
        hash.Add(global::Hyperfluid.Equality.Hash(LastUpdated));
        hash.Add(global::Hyperfluid.Equality.Hash(SearchIndex));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalCount));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableDataDocks));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
