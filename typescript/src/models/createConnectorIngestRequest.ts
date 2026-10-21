// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): CreateConnectorIngestRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connector_slug",
        "data_container_id",
        "params",
        "pipeline",
        "schema_name",
        "table_name",
      ]),
      connectorSlug: decodeString(json["connector_slug"], path, "connector_slug"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      params: decodeMap(json["params"], path, "params", (entry: any) => entry),
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tableName: decodeString(json["table_name"], path, "table_name"),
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
