// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A `(schema, table)` pair in a catalog's exposure allowlist. */
export interface ExposedTableRef {
  schemaName: string;
  tableName: string;
}

/** Converts `ExposedTableRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExposedTableRefSerializer = {
  parse(json: any, path = "$"): ExposedTableRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["schema_name", "table_name"]),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: ExposedTableRef): any {
    return {
      ...extraProperties(value, ["schemaName", "tableName"]),
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
