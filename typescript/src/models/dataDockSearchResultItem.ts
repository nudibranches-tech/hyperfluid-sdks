// this file is @generated
import { extraProperties } from "../json.js";

export interface DataDockSearchResultItem {
  /** The matching record (columns as indexed). */
  record: unknown;
  /** Fused relevance score (higher = more relevant). */
  score: number;
  /** Which search legs contributed (e.g. ["fts", "vector"]). */
  sources: string[];
}

/** Converts `DataDockSearchResultItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchResultItemSerializer = {
  parse(json: any): DataDockSearchResultItem {
    return {
      ...extraProperties(json, ["record", "score", "sources"]),
      record: json["record"],
      score: json["score"],
      sources: json["sources"],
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
