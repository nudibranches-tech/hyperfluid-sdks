// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type QueryResultColumn,
  QueryResultColumnSerializer,
} from "./queryResultColumn.js";

export interface QueryResult {
  columns: QueryResultColumn[];
  executionTimeMs: number;
  /** Whether the result holds more rows than `rows` does. */
  hasMore: boolean;
  queryId: string;
  rows: unknown[][];
  /**
   * Rows read from the statement. It is stopped at 10,000 rows, so 10,000
   * here means that it may have had more.
   */
  totalRows: number;
  trinoQueryId?: string | null | undefined;
}

/** Converts `QueryResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryResultSerializer = {
  parse(json: any, path = "$"): QueryResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "columns",
        "execution_time_ms",
        "has_more",
        "query_id",
        "rows",
        "total_rows",
        "trino_query_id",
      ]),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          QueryResultColumnSerializer.parse(item, decodePath(p, i))
      ),
      executionTimeMs: decodeInteger(
        json["execution_time_ms"],
        path,
        "execution_time_ms"
      ),
      hasMore: decodeBoolean(json["has_more"], path, "has_more"),
      queryId: decodeString(json["query_id"], path, "query_id"),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        decodeList(item, p, i, (item: any) => item)
      ),
      totalRows: decodeInteger(json["total_rows"], path, "total_rows"),
      trinoQueryId:
        json["trino_query_id"] != null
          ? decodeString(json["trino_query_id"], path, "trino_query_id")
          : json["trino_query_id"],
    };
  },

  serialize(value: QueryResult): any {
    return {
      ...extraProperties(value, [
        "columns",
        "executionTimeMs",
        "hasMore",
        "queryId",
        "rows",
        "totalRows",
        "trinoQueryId",
      ]),
      columns: value.columns.map((item: any) =>
        QueryResultColumnSerializer.serialize(item)
      ),
      execution_time_ms: value.executionTimeMs,
      has_more: value.hasMore,
      query_id: value.queryId,
      rows: value.rows,
      total_rows: value.totalRows,
      trino_query_id: value.trinoQueryId,
    };
  },
};
