// this file is @generated
import { extraProperties } from "../json.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/**
 * Connector-based ingest pipeline request: run an opendata connector and load
 * the result into an Iceberg table in the Trino catalog of the destination
 * data container (`data_container_id`).
 */
export interface CreateConnectorIngestRequest {
  /** Connector slug, e.g. `"world_bank"` or `"overture_places"`. */
  connectorSlug: string;
  /**
   * Destination Iceberg data container UUID; its Trino catalog receives the
   * table the connector data is loaded into.
   */
  dataContainerId: string;
  /**
   * Connector-specific parameters as a JSON object.
   * The shape is described by the connector's `params_schema` field from the
   * `/api/v1/opendata/connectors` endpoint.
   */
  params: { [key: string]: unknown };
  pipeline: PipelineMetadata;
  /** Trino schema name for the destination table. */
  schemaName: string;
  /** Trino table name to create (full-refresh each run). */
  tableName: string;
}

/** Converts `CreateConnectorIngestRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateConnectorIngestRequestSerializer = {
  parse(json: any): CreateConnectorIngestRequest {
    return {
      ...extraProperties(json, [
        "connector_slug",
        "data_container_id",
        "params",
        "pipeline",
        "schema_name",
        "table_name",
      ]),
      connectorSlug: json["connector_slug"],
      dataContainerId: json["data_container_id"],
      params: json["params"],
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      schemaName: json["schema_name"],
      tableName: json["table_name"],
    };
  },

  serialize(value: CreateConnectorIngestRequest): any {
    return {
      ...extraProperties(value, [
        "connectorSlug",
        "dataContainerId",
        "params",
        "pipeline",
        "schemaName",
        "tableName",
      ]),
      connector_slug: value.connectorSlug,
      data_container_id: value.dataContainerId,
      params: value.params,
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
