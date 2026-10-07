// this file is @generated
import { extraProperties } from "../json.js";
/** A `(schema, table)` pair in a catalog's exposure allowlist. */
export interface ExposedTableRef {
  schemaName: string;
  tableName: string;
}

/** Converts `ExposedTableRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExposedTableRefSerializer = {
  parse(json: any): ExposedTableRef {
    return {
      ...extraProperties(json, ["schema_name", "table_name"]),
      schemaName: json["schema_name"],
      tableName: json["table_name"],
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
