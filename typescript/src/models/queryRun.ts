// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type QueryResult, QueryResultSerializer } from "./queryResult.js";
import { type QueryRunError, QueryRunErrorSerializer } from "./queryRunError.js";
import { type QueryRunStatus, QueryRunStatusSerializer } from "./queryRunStatus.js";

export interface QueryRun {
  error?: QueryRunError | null | undefined;
  queryId: string;
  result?: QueryResult | null | undefined;
  status: QueryRunStatus | (string & {});
  /**
   * The timeout the run executes with, in seconds. Absent when this
   * console instance no longer tracks the run.
   */
  timeoutSeconds?: number | null | undefined;
}

/** Converts `QueryRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryRunSerializer = {
  parse(json: any, path = "$"): QueryRun {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "error",
        "query_id",
        "result",
        "status",
        "timeout_seconds",
      ]),
      error:
        json["error"] != null
          ? QueryRunErrorSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      queryId: decodeString(json["query_id"], path, "query_id"),
      result:
        json["result"] != null
          ? QueryResultSerializer.parse(json["result"], decodePath(path, "result"))
          : json["result"],
      status: QueryRunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      timeoutSeconds:
        json["timeout_seconds"] != null
          ? decodeInteger(json["timeout_seconds"], path, "timeout_seconds")
          : json["timeout_seconds"],
    };
  },

  serialize(value: QueryRun): any {
    return {
      ...extraProperties(value, [
        "error",
        "queryId",
        "result",
        "status",
        "timeoutSeconds",
      ]),
      error:
        value.error != null
          ? QueryRunErrorSerializer.serialize(value.error)
          : value.error,
      query_id: value.queryId,
      result:
        value.result != null
          ? QueryResultSerializer.serialize(value.result)
          : value.result,
      status: QueryRunStatusSerializer.serialize(value.status),
      timeout_seconds: value.timeoutSeconds,
    };
  },
};
