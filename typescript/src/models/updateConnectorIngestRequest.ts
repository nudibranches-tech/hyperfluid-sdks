// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/** Edit an open data import run by a connector. */
export interface UpdateConnectorIngestRequest {
  connectorSlug: string;
  dataContainerId: string;
  params: { [key: string]: unknown };
  schedule?: string | null | undefined;
  schemaName: string;
  tableName: string;
}

/** Converts `UpdateConnectorIngestRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateConnectorIngestRequestSerializer = {
  parse(json: any, path = "$"): UpdateConnectorIngestRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connector_slug",
        "data_container_id",
        "params",
        "schedule",
        "schema_name",
        "table_name",
      ]),
      connectorSlug: decodeString(json["connector_slug"], path, "connector_slug"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      params: decodeMap(json["params"], path, "params", (entry: any) => entry),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: UpdateConnectorIngestRequest): any {
    return {
      ...extraProperties(value, [
        "connectorSlug",
        "dataContainerId",
        "params",
        "schedule",
        "schemaName",
        "tableName",
      ]),
      connector_slug: value.connectorSlug,
      data_container_id: value.dataContainerId,
      params: value.params,
      schedule: value.schedule,
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
