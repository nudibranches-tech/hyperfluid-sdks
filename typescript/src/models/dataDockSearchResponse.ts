// this file is @generated
import { extraProperties } from "../json.js";
import {
  type DataDockSearchResultItem,
  DataDockSearchResultItemSerializer,
} from "./dataDockSearchResultItem.js";

export interface DataDockSearchResponse {
  results: DataDockSearchResultItem[];
  tookMs: number;
  total: number;
}

/** Converts `DataDockSearchResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchResponseSerializer = {
  parse(json: any): DataDockSearchResponse {
    return {
      ...extraProperties(json, ["results", "took_ms", "total"]),
      results: json["results"].map((item: any) =>
        DataDockSearchResultItemSerializer.parse(item)
      ),
      tookMs: json["took_ms"],
      total: json["total"],
    };
  },

  serialize(value: DataDockSearchResponse): any {
    return {
      ...extraProperties(value, ["results", "tookMs", "total"]),
      results: value.results.map((item: any) =>
        DataDockSearchResultItemSerializer.serialize(item)
      ),
      took_ms: value.tookMs,
      total: value.total,
    };
  },
};
