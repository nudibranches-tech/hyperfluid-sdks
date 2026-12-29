// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface FlinkSqlCatalogsResponse {
  catalogs: string[];
}

/** Converts `FlinkSqlCatalogsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSqlCatalogsResponseSerializer = {
  parse(json: any, path = "$"): FlinkSqlCatalogsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalogs"]),
      catalogs: decodeList(
        json["catalogs"],
        path,
        "catalogs",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: FlinkSqlCatalogsResponse): any {
    return {
      ...extraProperties(value, ["catalogs"]),
      catalogs: value.catalogs,
    };
  },
};
