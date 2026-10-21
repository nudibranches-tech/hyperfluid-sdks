// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Metadata storage configuration (Trino/Iceberg for document metadata) */
export interface MetadataStorageConfig {
  /** Data Container ID for the Iceberg catalog (DataDock is resolved automatically) */
  dataContainerId: string;
  /** Trino schema name */
  schemaName: string;
  /** Trino table name */
  tableName: string;
}

/** Converts `MetadataStorageConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetadataStorageConfigSerializer = {
  parse(json: any, path = "$"): MetadataStorageConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_container_id", "schema_name", "table_name"]),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: MetadataStorageConfig): any {
    return {
      ...extraProperties(value, ["dataContainerId", "schemaName", "tableName"]),
      data_container_id: value.dataContainerId,
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
