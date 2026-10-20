// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Curated request: the Bifrost hybrid-search knobs (fusion strategy,
 * per-leg candidate limits, precomputed vectors, column weights) stay behind
 * server-side defaults; callers say what to search, where, and how much.
 */
export interface DataDockSearchRequest {
  /** Catalog containing the table. */
  catalog: string;
  /** Text columns the index is built over. */
  columns: string[];
  /** Final number of results (default 20, max 100). */
  limit?: number | null | undefined;
  /**
   * Optional byte budget for the returned records. Whole records are dropped from
   * the tail of the ranking until the set fits, while `total` keeps reporting how
   * many matched — so a caller can tell a bounded set from an exhausted one.
   *
   * Why a byte budget as well as `limit`: rows have no fixed size, so a count
   * cannot express "fit in what I can read". A dozen hits are a few kilobytes on a
   * corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the
   * consumer — how much context it has — rather than to the data (#3234).
   *
   * Omit it for the previous behaviour: unbounded, however large the documents are.
   */
  maxBytes?: number | null | undefined;
  /** Text to search for; used for both keyword (BM25) and semantic legs. */
  query: string;
  /** Schema containing the table. */
  schema: string;
  /** Table to search. */
  table: string;
}

/** Converts `DataDockSearchRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchRequestSerializer = {
  parse(json: any, path = "$"): DataDockSearchRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "catalog",
        "columns",
        "limit",
        "max_bytes",
        "query",
        "schema",
        "table",
      ]),
      catalog: decodeString(json["catalog"], path, "catalog"),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      limit:
        json["limit"] != null
          ? decodeInteger(json["limit"], path, "limit")
          : json["limit"],
      maxBytes:
        json["max_bytes"] != null
          ? decodeInteger(json["max_bytes"], path, "max_bytes")
          : json["max_bytes"],
      query: decodeString(json["query"], path, "query"),
      schema: decodeString(json["schema"], path, "schema"),
      table: decodeString(json["table"], path, "table"),
    };
  },

  serialize(value: DataDockSearchRequest): any {
    return {
      ...extraProperties(value, [
        "catalog",
        "columns",
        "limit",
        "maxBytes",
        "query",
        "schema",
        "table",
      ]),
      catalog: value.catalog,
      columns: value.columns,
      limit: value.limit,
      max_bytes: value.maxBytes,
      query: value.query,
      schema: value.schema,
      table: value.table,
    };
  },
};
