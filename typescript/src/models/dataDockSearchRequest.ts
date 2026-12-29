// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DataDockSearchFilter,
  DataDockSearchFilterSerializer,
} from "./dataDockSearchFilter.js";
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
  /**
   * Optional conditions on columns of the table, at most 20. A result meets
   * all of them.
   */
  filters?: DataDockSearchFilter[] | null | undefined;
  /** Final number of results (default 20, max 100). */
  limit?: number | null | undefined;
  /**
   * Optional byte budget for the returned records. Whole records are dropped from
   * the tail of the ranking until the set fits, while `total` keeps reporting how
   * many matched — so a caller can tell a bounded set from an exhausted one.
   */
  maxBytes?: number | null | undefined;
  /** Text to search for; used for both keyword (BM25) and semantic legs. */
  query: string;
  /**
   * Columns each returned record carries; defaults to `columns`. List what a
   * reader needs beside the searched text, such as a document name or an id.
   * A row's `rls_labels` are never returned.
   */
  returnColumns?: string[] | null | undefined;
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
        "filters",
        "limit",
        "max_bytes",
        "query",
        "return_columns",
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
      filters:
        json["filters"] != null
          ? decodeList(
              json["filters"],
              path,
              "filters",
              (item: any, p: string, i: number) =>
                DataDockSearchFilterSerializer.parse(item, decodePath(p, i))
            )
          : json["filters"],
      limit:
        json["limit"] != null
          ? decodeInteger(json["limit"], path, "limit")
          : json["limit"],
      maxBytes:
        json["max_bytes"] != null
          ? decodeInteger(json["max_bytes"], path, "max_bytes")
          : json["max_bytes"],
      query: decodeString(json["query"], path, "query"),
      returnColumns:
        json["return_columns"] != null
          ? decodeList(
              json["return_columns"],
              path,
              "return_columns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["return_columns"],
      schema: decodeString(json["schema"], path, "schema"),
      table: decodeString(json["table"], path, "table"),
    };
  },

  serialize(value: DataDockSearchRequest): any {
    return {
      ...extraProperties(value, [
        "catalog",
        "columns",
        "filters",
        "limit",
        "maxBytes",
        "query",
        "returnColumns",
        "schema",
        "table",
      ]),
      catalog: value.catalog,
      columns: value.columns,
      filters:
        value.filters != null
          ? value.filters.map((item: any) =>
              DataDockSearchFilterSerializer.serialize(item)
            )
          : value.filters,
      limit: value.limit,
      max_bytes: value.maxBytes,
      query: value.query,
      return_columns: value.returnColumns,
      schema: value.schema,
      table: value.table,
    };
  },
};
