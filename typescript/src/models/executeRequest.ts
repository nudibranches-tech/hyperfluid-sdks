// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface ExecuteRequest {
  dataDockId: string;
  /**
   * Rows a `SELECT` without a `LIMIT` of its own may return, at least 1.
   * Omitted, the server default applies. No statement returns more than
   * 10,000 rows, whatever its limit.
   */
  limit?: number | null | undefined;
  /**
   * Id for the run's history entry, chosen by the caller so it can cancel
   * the run while it executes. Generated server-side when absent.
   */
  queryId?: string | null | undefined;
  /**
   * Refuse the statement with a 400 unless it only reads (`SELECT`, `WITH`,
   * `VALUES`, `TABLE`, `SHOW`, `DESCRIBE`, `EXPLAIN`). Nothing runs then.
   */
  readOnly?: boolean | undefined;
  sql: string;
  /**
   * Seconds before the statement is cancelled. Must sit inside the range
   * `GET /api/v1/harbors/{harbor_id}/tiny-query/limits` returns; omitted,
   * the server default applies.
   */
  timeoutSeconds?: number | null | undefined;
}

/** Converts `ExecuteRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecuteRequestSerializer = {
  parse(json: any, path = "$"): ExecuteRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "data_dock_id",
        "limit",
        "query_id",
        "read_only",
        "sql",
        "timeout_seconds",
      ]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      limit:
        json["limit"] != null
          ? decodeInteger(json["limit"], path, "limit")
          : json["limit"],
      queryId:
        json["query_id"] != null
          ? decodeString(json["query_id"], path, "query_id")
          : json["query_id"],
      readOnly:
        json["read_only"] != null
          ? decodeBoolean(json["read_only"], path, "read_only")
          : undefined,
      sql: decodeString(json["sql"], path, "sql"),
      timeoutSeconds:
        json["timeout_seconds"] != null
          ? decodeInteger(json["timeout_seconds"], path, "timeout_seconds")
          : json["timeout_seconds"],
    };
  },

  serialize(value: ExecuteRequest): any {
    return {
      ...extraProperties(value, [
        "dataDockId",
        "limit",
        "queryId",
        "readOnly",
        "sql",
        "timeoutSeconds",
      ]),
      data_dock_id: value.dataDockId,
      limit: value.limit,
      query_id: value.queryId,
      read_only: value.readOnly,
      sql: value.sql,
      timeout_seconds: value.timeoutSeconds,
    };
  },
};
