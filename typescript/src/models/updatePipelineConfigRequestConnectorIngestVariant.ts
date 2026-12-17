// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateConnectorIngestRequest,
  UpdateConnectorIngestRequestSerializer,
} from "./updateConnectorIngestRequest.js";
/** An open data import run by a connector. */
export interface UpdatePipelineConfigRequestConnectorIngestVariant
  extends UpdateConnectorIngestRequest {
  type: "connector_ingest";
}

/** Converts `UpdatePipelineConfigRequestConnectorIngestVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestConnectorIngestVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestConnectorIngestVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "connector_slug",
        "data_container_id",
        "params",
        "schedule",
        "schema_name",
        "table_name",
      ]),
      ...pickProperties(UpdateConnectorIngestRequestSerializer.parse(json, path), [
        "connectorSlug",
        "dataContainerId",
        "params",
        "schedule",
        "schemaName",
        "tableName",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "connector_ingest")
          : "connector_ingest",
    };
  },

  serialize(value: UpdatePipelineConfigRequestConnectorIngestVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "connectorSlug",
        "dataContainerId",
        "params",
        "schedule",
        "schemaName",
        "tableName",
      ]),
      ...pickProperties(UpdateConnectorIngestRequestSerializer.serialize(value), [
        "connector_slug",
        "data_container_id",
        "params",
        "schedule",
        "schema_name",
        "table_name",
      ]),
      type: value.type ?? "connector_ingest",
    };
  },
};
