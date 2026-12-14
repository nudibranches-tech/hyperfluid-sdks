// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the query history list (a scheduled query's runs, or a
 * user's own history). A closed vocabulary: the repository maps each variant
 * to a fixed `ORDER BY` fragment, so caller input never reaches the SQL.
 */
export const QueryHistorySort = {
  CreatedAt: "created_at",
  Status: "status",
  ExecutionTimeMs: "execution_time_ms",
  RowsReturned: "rows_returned",
} as const;
export type QueryHistorySort = (typeof QueryHistorySort)[keyof typeof QueryHistorySort];

/** Converts `QueryHistorySort` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryHistorySortSerializer = {
  parse(json: any, path = "$"): QueryHistorySort {
    return decodeString(json, path) as QueryHistorySort;
  },

  serialize(value: QueryHistorySort | (string & {})): any {
    return value;
  },
};
