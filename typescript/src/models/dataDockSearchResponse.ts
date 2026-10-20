// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): DataDockSearchResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["results", "took_ms", "total"]),
      results: decodeList(
        json["results"],
        path,
        "results",
        (item: any, p: string, i: number) =>
          DataDockSearchResultItemSerializer.parse(item, decodePath(p, i))
      ),
      tookMs: decodeInteger(json["took_ms"], path, "took_ms"),
      total: decodeInteger(json["total"], path, "total"),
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
