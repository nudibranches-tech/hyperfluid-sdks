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
/// Request to create an Iceberg table. <c>columns</c> is required: a request without it gets a 400.
/// </summary>
public sealed partial record CreateIcebergTableMetadataRequest
{
    /// <summary>The <c>columns</c> property.</summary>
    [JsonPropertyName("columns")]
    public IReadOnlyList<IcebergColumnDefinition>? Columns { get; init; }

    /// <summary>
    /// Ignored: the DDL is rendered from <c>columns</c>.
    /// </summary>
    [JsonPropertyName("ddl_statement")]
    [Obsolete("Deprecated by the API.")]
    public string? DdlStatement { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>medallion_tier</c> property.</summary>
    [JsonPropertyName("medallion_tier")]
    public MedallionTier? MedallionTier { get; init; }

    /// <summary>The <c>partition_by</c> property.</summary>
    [JsonPropertyName("partition_by")]
    public IReadOnlyList<string>? PartitionBy { get; init; }

    /// <summary>The <c>primary_key</c> property.</summary>
    [JsonPropertyName("primary_key")]
    public IReadOnlyList<string>? PrimaryKey { get; init; }

    /// <summary>
    /// The schema's <c>id</c> as listed. The nil id listed for a schema the console
    /// never registered is accepted along with <c>schema_name</c>.
    /// </summary>
    [JsonPropertyName("schema_id")]
    public required Guid SchemaId { get; init; }

    /// <summary>
    /// Required when <c>schema_id</c> is nil, ignored otherwise.
    /// </summary>
    [JsonPropertyName("schema_name")]
    public string? SchemaName { get; init; }

    /// <summary>The <c>sort_order</c> property.</summary>
    [JsonPropertyName("sort_order")]
    public IReadOnlyList<string>? SortOrder { get; init; }

    /// <summary>The <c>table_name</c> property.</summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The <c>table_properties</c> property.</summary>
    [JsonPropertyName("table_properties")]
    public JsonNode? TableProperties { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateIcebergTableMetadataRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Columns, other.Columns)
        && global::Hyperfluid.Equality.Equal(DdlStatement, other.DdlStatement)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(MedallionTier, other.MedallionTier)
        && global::Hyperfluid.Equality.Equal(PartitionBy, other.PartitionBy)
        && global::Hyperfluid.Equality.Equal(PrimaryKey, other.PrimaryKey)
        && global::Hyperfluid.Equality.Equal(SchemaId, other.SchemaId)
        && global::Hyperfluid.Equality.Equal(SchemaName, other.SchemaName)
        && global::Hyperfluid.Equality.Equal(SortOrder, other.SortOrder)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(TableProperties, other.TableProperties)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Columns));
        hash.Add(global::Hyperfluid.Equality.Hash(DdlStatement));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(MedallionTier));
        hash.Add(global::Hyperfluid.Equality.Hash(PartitionBy));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryKey));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaId));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(SortOrder));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(TableProperties));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
