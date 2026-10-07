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
/// Connector-based ingest pipeline request: run an opendata connector and load
/// the result into an Iceberg table in the Trino catalog of the destination
/// data container (<c>data_container_id</c>).
/// </summary>
public sealed partial record CreateConnectorIngestRequest
{
    /// <summary>
    /// Connector slug, e.g. <c>"world_bank"</c> or <c>"overture_places"</c>.
    /// </summary>
    [JsonPropertyName("connector_slug")]
    public required string ConnectorSlug { get; init; }

    /// <summary>
    /// Destination Iceberg data container UUID; its Trino catalog receives the
    /// table the connector data is loaded into.
    /// </summary>
    [JsonPropertyName("data_container_id")]
    public required Guid DataContainerId { get; init; }

    /// <summary>
    /// Connector-specific parameters as a JSON object.
    /// The shape is described by the connector's <c>params_schema</c> field from the
    /// <c>/api/v1/opendata/connectors</c> endpoint.
    /// </summary>
    [JsonPropertyName("params")]
    public required IReadOnlyDictionary<string, JsonNode> Params { get; init; }

    /// <summary>The <c>pipeline</c> property.</summary>
    [JsonPropertyName("pipeline")]
    public required PipelineMetadata Pipeline { get; init; }

    /// <summary>
    /// Trino schema name for the destination table.
    /// </summary>
    [JsonPropertyName("schema_name")]
    public required string SchemaName { get; init; }

    /// <summary>
    /// Trino table name to create (full-refresh each run).
    /// </summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateConnectorIngestRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ConnectorSlug, other.ConnectorSlug)
        && global::Hyperfluid.Equality.Equal(DataContainerId, other.DataContainerId)
        && global::Hyperfluid.Equality.Equal(Params, other.Params)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(SchemaName, other.SchemaName)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectorSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(DataContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(Params));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
