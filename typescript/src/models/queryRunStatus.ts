// this file is @generated
import { decodeString } from "../decode.js";
/** Where a run started with `POST /api/v1/tiny-query/runs` stands. */
export const QueryRunStatus = {
  Running: "running",
  Completed: "completed",
  Failed: "failed",
} as const;
export type QueryRunStatus = (typeof QueryRunStatus)[keyof typeof QueryRunStatus];

/** Converts `QueryRunStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryRunStatusSerializer = {
  parse(json: any, path = "$"): QueryRunStatus {
    return decodeString(json, path) as QueryRunStatus;
  },

  serialize(value: QueryRunStatus | (string & {})): any {
    return value;
  },
};
