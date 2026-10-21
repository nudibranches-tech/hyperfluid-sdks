// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type HfCollumn, HfCollumnSerializer } from "./hfCollumn.js";

export interface HfTable {
  catalogName: string;
  columns: HfCollumn[];
  /** The relation is a view, not a base table. */
  isView?: boolean | undefined;
  schemaName: string;
  tableName: string;
}

/** Converts `HfTable` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfTableSerializer = {
  parse(json: any, path = "$"): HfTable {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "catalog_name",
        "columns",
        "is_view",
        "schema_name",
        "table_name",
      ]),
      catalogName: decodeString(json["catalog_name"], path, "catalog_name"),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          HfCollumnSerializer.parse(item, decodePath(p, i))
      ),
      isView:
        json["is_view"] != null
          ? decodeBoolean(json["is_view"], path, "is_view")
          : undefined,
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: HfTable): any {
    return {
      ...extraProperties(value, [
        "catalogName",
        "columns",
        "isView",
        "schemaName",
        "tableName",
      ]),
      catalog_name: value.catalogName,
      columns: value.columns.map((item: any) => HfCollumnSerializer.serialize(item)),
      is_view: value.isView,
      schema_name: value.schemaName,
      table_name: value.tableName,
    };
  },
};
