// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface RefreshDataDocksResponse {
  message: string;
  refreshedCount: number;
  totalCount: number;
}

/** Converts `RefreshDataDocksResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefreshDataDocksResponseSerializer = {
  parse(json: any, path = "$"): RefreshDataDocksResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "refreshed_count", "total_count"]),
      message: decodeString(json["message"], path, "message"),
      refreshedCount: decodeInteger(json["refreshed_count"], path, "refreshed_count"),
      totalCount: decodeInteger(json["total_count"], path, "total_count"),
    };
  },

  serialize(value: RefreshDataDocksResponse): any {
    return {
      ...extraProperties(value, ["message", "refreshedCount", "totalCount"]),
      message: value.message,
      refreshed_count: value.refreshedCount,
      total_count: value.totalCount,
    };
  },
};
