// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * One table of the catalog as seen by the curation page: present in the
 * introspected Trino metadata, flagged with its current Bifrost visibility.
 */
export interface CatalogExposureTableEntry {
  columnCount: number;
  exposed: boolean;
  schemaName: string;
  tableName: string;
}

/** Converts `CatalogExposureTableEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogExposureTableEntrySerializer = {
  parse(json: any, path = "$"): CatalogExposureTableEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["column_count", "exposed", "schema_name", "table_name"]),
      columnCount: decodeInteger(json["column_count"], path, "column_count"),
      exposed: decodeBoolean(json["exposed"], path, "exposed"),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: CatalogExposureTableEntry): any {
    return {
      ...extraProperties(value, ["columnCount", "exposed", "schemaName", "tableName"]),
      column_count: value.columnCount,
      exposed: value.exposed,
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
