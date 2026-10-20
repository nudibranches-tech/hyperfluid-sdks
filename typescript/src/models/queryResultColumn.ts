// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface QueryResultColumn {
  dataType: string;
  name: string;
}

/** Converts `QueryResultColumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryResultColumnSerializer = {
  parse(json: any, path = "$"): QueryResultColumn {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: decodeString(json["data_type"], path, "data_type"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: QueryResultColumn): any {
    return {
      ...extraProperties(value, ["dataType", "name"]),
      data_type: value.dataType,
      name: value.name,
    };
  },
};
