// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TableDataProductResponse</c> object.</summary>
public sealed partial record TableDataProductResponse
{
    /// <summary>The <c>catalog_name</c> property.</summary>
    [JsonPropertyName("catalog_name")]
    public required string CatalogName { get; init; }

    /// <summary>The <c>column_count</c> property.</summary>
    [JsonPropertyName("column_count")]
    public required int ColumnCount { get; init; }

    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public required IReadOnlyList<TableColumnResponse> Columns { get; init; }

    /// <summary>The <c>data_dock_host</c> property.</summary>
    [JsonPropertyName("data_dock_host")]
    public required string DataDockHost { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required string DataDockId { get; init; }

    /// <summary>The <c>data_dock_name</c> property.</summary>
    [JsonPropertyName("data_dock_name")]
    public required string DataDockName { get; init; }

    /// <summary>The <c>data_dock_port</c> property.</summary>
    [JsonPropertyName("data_dock_port")]
    public required int DataDockPort { get; init; }

    /// <summary>The <c>data_dock_type</c> property.</summary>
    [JsonPropertyName("data_dock_type")]
    public required string DataDockType { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>last_refreshed</c> property.</summary>
    [JsonPropertyName("last_refreshed")]
    public DateTimeOffset? LastRefreshed { get; init; }

    /// <summary>The <c>schema_name</c> property.</summary>
    [JsonPropertyName("schema_name")]
    public required string SchemaName { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>table_name</c> property.</summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TableDataProductResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CatalogName, other.CatalogName)
        && global::Hyperfluid.Equality.Equal(ColumnCount, other.ColumnCount)
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(DataDockHost, other.DataDockHost)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(DataDockName, other.DataDockName)
        && global::Hyperfluid.Equality.Equal(DataDockPort, other.DataDockPort)
        && global::Hyperfluid.Equality.Equal(DataDockType, other.DataDockType)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastRefreshed, other.LastRefreshed)
        && global::Hyperfluid.Equality.Equal(SchemaName, other.SchemaName)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CatalogName));
        hash.Add(global::Hyperfluid.Equality.Hash(ColumnCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockHost));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockName));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockPort));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockType));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRefreshed));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
