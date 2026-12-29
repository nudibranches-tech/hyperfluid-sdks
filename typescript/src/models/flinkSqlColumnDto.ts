// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface FlinkSqlColumnDto {
  /** The column's SQL type (`INT`, `VARCHAR(2147483647)`, ...). */
  dataType: string;
  name: string;
}

/** Converts `FlinkSqlColumnDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSqlColumnDtoSerializer = {
  parse(json: any, path = "$"): FlinkSqlColumnDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: decodeString(json["data_type"], path, "data_type"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: FlinkSqlColumnDto): any {
    return {
      ...extraProperties(value, ["dataType", "name"]),
      data_type: value.dataType,
      name: value.name,
    };
  },
};
