// this file is @generated
import { extraProperties } from "../json.js";
import { type HfCollumn, HfCollumnSerializer } from "./hfCollumn.js";

export interface HfTable {
  catalogName: string;
  columns: HfCollumn[];
  schemaName: string;
  tableName: string;
}

/** Converts `HfTable` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfTableSerializer = {
  parse(json: any): HfTable {
    return {
      ...extraProperties(json, ["catalog_name", "columns", "schema_name", "table_name"]),
      catalogName: json["catalog_name"],
      columns: json["columns"].map((item: any) => HfCollumnSerializer.parse(item)),
      schemaName: json["schema_name"],
      tableName: json["table_name"],
    };
  },

  serialize(value: HfTable): any {
    return {
      ...extraProperties(value, ["catalogName", "columns", "schemaName", "tableName"]),
      catalog_name: value.catalogName,
      columns: value.columns.map((item: any) => HfCollumnSerializer.serialize(item)),
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
