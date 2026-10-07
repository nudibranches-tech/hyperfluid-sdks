// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CatalogExposureResponse</c> object.</summary>
public sealed partial record CatalogExposureResponse
{
    /// <summary>The <c>exposed_tables</c> property.</summary>
    [JsonPropertyName("exposed_tables")]
    public required int ExposedTables { get; init; }

    /// <summary>The <c>exposure_mode</c> property.</summary>
    [JsonPropertyName("exposure_mode")]
    public required ExposureMode ExposureMode { get; init; }

    /// <summary>
    /// Tables known from the last Trino introspection (unfiltered).
    /// </summary>
    [JsonPropertyName("tables")]
    public required IReadOnlyList<CatalogExposureTableEntry> Tables { get; init; }

    /// <summary>The <c>total_tables</c> property.</summary>
    [JsonPropertyName("total_tables")]
    public required int TotalTables { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogExposureResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExposedTables, other.ExposedTables)
        && global::Hyperfluid.Equality.Equal(ExposureMode, other.ExposureMode)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(TotalTables, other.TotalTables)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExposedTables));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposureMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalTables));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
