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
/// One page of <c>GET /data-containers/{data_container_id}/optimize/history</c>.
/// </summary>
/// <remarks>
/// Same pagination contract as <c>PipelinesPage</c> (<c>data</c>/<c>total</c>/<c>page</c>/<c>limit</c>).
/// </remarks>
public sealed partial record IcebergOptimizeRunsPage
{
    /// <summary>
    /// Newest first. Each run comes without its heavy fields (<c>error_details</c>,
    /// <c>log_output</c> and <c>table_results</c> are <c>null</c>); the run's own route
    /// returns them.
    /// </summary>
    [JsonPropertyName("data")]
    public required IReadOnlyList<IcebergOptimizeRun> Data { get; init; }

    /// <summary>
    /// Page size actually served.
    /// </summary>
    [JsonPropertyName("limit")]
    public required long Limit { get; init; }

    /// <summary>
    /// Zero-based page index actually served.
    /// </summary>
    [JsonPropertyName("page")]
    public required long Page { get; init; }

    /// <summary>
    /// Every run of this catalog, ignoring <c>page</c>/<c>limit</c>.
    /// </summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergOptimizeRunsPage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(Page, other.Page)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(Page));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
