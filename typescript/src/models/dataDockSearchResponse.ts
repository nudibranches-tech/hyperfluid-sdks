// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import {
  type DataDockSearchResultItem,
  DataDockSearchResultItemSerializer,
} from "./dataDockSearchResultItem.js";

export interface DataDockSearchResponse {
  /**
   * Whether the full-text half of the search ran. When false, the results
   * come from the vector half alone. Absent when the search backend is a
   * version that does not report it.
   */
  ftsSucceeded?: boolean | null | undefined;
  results: DataDockSearchResultItem[];
  tookMs: number;
  total: number;
  /**
   * Whether the query was matched on its spelling (character n-grams) instead
   * of its meaning, because no embedding model is configured. Absent when the
   * search backend is a version that does not report it.
   */
  vectorFallback?: boolean | null | undefined;
  /**
   * Whether the vector half of the search ran. When false, the results come
   * from the full-text half alone: nothing was matched by meaning. Absent
   * when the search backend is a version that does not report it.
   */
  vectorSucceeded?: boolean | null | undefined;
}

/** Converts `DataDockSearchResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchResponseSerializer = {
  parse(json: any, path = "$"): DataDockSearchResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "fts_succeeded",
        "results",
        "took_ms",
        "total",
        "vector_fallback",
        "vector_succeeded",
      ]),
      ftsSucceeded:
        json["fts_succeeded"] != null
          ? decodeBoolean(json["fts_succeeded"], path, "fts_succeeded")
          : json["fts_succeeded"],
      results: decodeList(
        json["results"],
        path,
        "results",
        (item: any, p: string, i: number) =>
          DataDockSearchResultItemSerializer.parse(item, decodePath(p, i))
      ),
      tookMs: decodeInteger(json["took_ms"], path, "took_ms"),
      total: decodeInteger(json["total"], path, "total"),
      vectorFallback:
        json["vector_fallback"] != null
          ? decodeBoolean(json["vector_fallback"], path, "vector_fallback")
          : json["vector_fallback"],
      vectorSucceeded:
        json["vector_succeeded"] != null
          ? decodeBoolean(json["vector_succeeded"], path, "vector_succeeded")
          : json["vector_succeeded"],
    };
  },

  serialize(value: DataDockSearchResponse): any {
    return {
      ...extraProperties(value, [
        "ftsSucceeded",
        "results",
        "tookMs",
        "total",
        "vectorFallback",
        "vectorSucceeded",
      ]),
      fts_succeeded: value.ftsSucceeded,
      results: value.results.map((item: any) =>
        DataDockSearchResultItemSerializer.serialize(item)
      ),
      took_ms: value.tookMs,
      total: value.total,
      vector_fallback: value.vectorFallback,
      vector_succeeded: value.vectorSucceeded,
    };
  },
};
