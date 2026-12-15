// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DbColumn, DbColumnSerializer } from "./dbColumn.js";
/** A table of the database as the migrations leave it. */
export interface DbTable {
  columns: DbColumn[];
  /** The migration file that created it. */
  createdIn: string;
  name: string;
}

/** Converts `DbTable` values from (`parse`) and to (`serialize`) their JSON form. */
export const DbTableSerializer = {
  parse(json: any, path = "$"): DbTable {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["columns", "created_in", "name"]),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          DbColumnSerializer.parse(item, decodePath(p, i))
      ),
      createdIn: decodeString(json["created_in"], path, "created_in"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: DbTable): any {
    return {
      ...extraProperties(value, ["columns", "createdIn", "name"]),
      columns: value.columns.map((item: any) => DbColumnSerializer.serialize(item)),
      created_in: value.createdIn,
      name: value.name,
    };
  },
};
