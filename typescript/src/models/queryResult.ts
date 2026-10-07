// this file is @generated
import { extraProperties } from "../json.js";
import {
  type QueryResultColumn,
  QueryResultColumnSerializer,
} from "./queryResultColumn.js";

export interface QueryResult {
  columns: QueryResultColumn[];
  executionTimeMs: number;
  hasMore: boolean;
  queryId: string;
  rows: unknown[][];
  totalRows: number;
  trinoQueryId?: string | null | undefined;
}

/** Converts `QueryResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryResultSerializer = {
  parse(json: any): QueryResult {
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
      columns: json["columns"].map((item: any) =>
        QueryResultColumnSerializer.parse(item)
      ),
      executionTimeMs: json["execution_time_ms"],
      hasMore: json["has_more"],
      queryId: json["query_id"],
      rows: json["rows"],
      totalRows: json["total_rows"],
      trinoQueryId: json["trino_query_id"],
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
