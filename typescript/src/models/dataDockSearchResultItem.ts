// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface DataDockSearchResultItem {
  /** The matching record, narrowed to `return_columns` (`columns` by default). */
  record: unknown;
  /** Fused relevance score (higher = more relevant). */
  score: number;
  /** Which search legs contributed (e.g. ["fts", "vector"]). */
  sources: string[];
}

/** Converts `DataDockSearchResultItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchResultItemSerializer = {
  parse(json: any, path = "$"): DataDockSearchResultItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["record", "score", "sources"]),
      record: json["record"],
      score: decodeNumber(json["score"], path, "score"),
      sources: decodeList(
        json["sources"],
        path,
        "sources",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: DataDockSearchResultItem): any {
    return {
      ...extraProperties(value, ["record", "score", "sources"]),
      record: value.record,
      score: value.score,
      sources: value.sources,
    };
  },
};
