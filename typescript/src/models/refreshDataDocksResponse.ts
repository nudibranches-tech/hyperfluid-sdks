// this file is @generated
import { extraProperties } from "../json.js";

export interface RefreshDataDocksResponse {
  message: string;
  refreshedCount: number;
  totalCount: number;
}

/** Converts `RefreshDataDocksResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefreshDataDocksResponseSerializer = {
  parse(json: any): RefreshDataDocksResponse {
    return {
      ...extraProperties(json, ["message", "refreshed_count", "total_count"]),
      message: json["message"],
      refreshedCount: json["refreshed_count"],
      totalCount: json["total_count"],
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
