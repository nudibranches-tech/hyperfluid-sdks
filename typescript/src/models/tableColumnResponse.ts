// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface TableColumnResponse {
  dataType: string;
  name: string;
}

/** Converts `TableColumnResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableColumnResponseSerializer = {
  parse(json: any, path = "$"): TableColumnResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: decodeString(json["data_type"], path, "data_type"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: TableColumnResponse): any {
    return {
      ...extraProperties(value, ["dataType", "name"]),
      data_type: value.dataType,
      name: value.name,
    };
  },
};
