// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A column of the database as the migrations leave it. */
export interface DbColumn {
  /** The migration file that added it. */
  addedIn: string;
  name: string;
  /** Its declared type (`TEXT`, `INTEGER`…); absent when the migration declares none. */
  sqlType?: string | null | undefined;
}

/** Converts `DbColumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const DbColumnSerializer = {
  parse(json: any, path = "$"): DbColumn {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["added_in", "name", "sql_type"]),
      addedIn: decodeString(json["added_in"], path, "added_in"),
      name: decodeString(json["name"], path, "name"),
      sqlType:
        json["sql_type"] != null
          ? decodeString(json["sql_type"], path, "sql_type")
          : json["sql_type"],
    };
  },

  serialize(value: DbColumn): any {
    return {
      ...extraProperties(value, ["addedIn", "name", "sqlType"]),
      added_in: value.addedIn,
      name: value.name,
      sql_type: value.sqlType,
    };
  },
};
