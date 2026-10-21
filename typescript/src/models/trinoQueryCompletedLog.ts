// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodeString,
} from "../decode.js";
/** A query-completion event, distilled from Trino's `QueryCompletedEvent`. */
export interface TrinoQueryCompletedLog {
  clientSource?: string | null | undefined;
  /**
   * The `hf_trace:` tag the submitting Hyperfluid client put in the
   * statement — tinyQuery's history entry id, or Bifrost's access-event
   * `query_id` — so the audit trace joins back to that client's own record.
   * Absent for any other client (`trino-cli`, a JDBC driver, …).
   */
  clientTraceTag?: string | null | undefined;
  /** `catalog.schema.table.column`, from `metadata.tables[].columns[]`. */
  columnsAccessed: string[];
  completedAt: Date;
  cpuTimeMs?: number | null | undefined;
  createdAt: Date;
  /**
   * The console DB data-dock id — resolved from the URL path by the
   * handler, NEVER trusted from the body (Trino has no notion of it).
   */
  dataDockId: string;
  errorCode?: string | null | undefined;
  /**
   * The Trino event, hygiene-stripped (huge plan/operator-summary/GC-stats
   * fields removed, warnings collapsed to `{code, message}`) but otherwise
   * verbatim.
   */
  event: { [key: string]: unknown };
  failureMessage?: string | null | undefined;
  inputBytes?: number | null | undefined;
  inputRows?: number | null | undefined;
  outputBytes?: number | null | undefined;
  outputRows?: number | null | undefined;
  peakMemoryBytes?: number | null | undefined;
  queryId: string;
  /** `FINISHED` / `FAILED` (Trino's `QueryState` enum, passed through verbatim). */
  queryState: string;
  /**
   * Trino's `QueryType` (`SELECT`, `INSERT`, `DATA_DEFINITION`, …) from
   * `context.queryType`; absent on rows ingested before it was distilled.
   */
  queryType?: string | null | undefined;
  queuedTimeMs?: number | null | undefined;
  /**
   * Always present: `metadata.query` is mandatory (see
   * [`build_trino_query_completed_log`]), just possibly capped. The
   * `/* hf_trace:… *\/` comment Hyperfluid's own clients attach is peeled
   * off into [`Self::client_trace_tag`] first, so this is the statement as
   * the caller wrote it.
   */
  sql: string;
  /**
   * [`hf_lib_query_engine::sql_fingerprint::sql_fingerprint_hash`] of the
   * tag-stripped statement: literals and whitespace collapsed, then hashed,
   * so re-runs of one dashboard query share a value to group on.
   */
  sqlFingerprint: string;
  sqlTruncated: boolean;
  tablesTouched: string[];
  updateType?: string | null | undefined;
  wallTimeMs?: number | null | undefined;
}

/** Converts `TrinoQueryCompletedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoQueryCompletedLogSerializer = {
  parse(json: any, path = "$"): TrinoQueryCompletedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_source",
        "client_trace_tag",
        "columns_accessed",
        "completed_at",
        "cpu_time_ms",
        "created_at",
        "data_dock_id",
        "error_code",
        "event",
        "failure_message",
        "input_bytes",
        "input_rows",
        "output_bytes",
        "output_rows",
        "peak_memory_bytes",
        "query_id",
        "query_state",
        "query_type",
        "queued_time_ms",
        "sql",
        "sql_fingerprint",
        "sql_truncated",
        "tables_touched",
        "update_type",
        "wall_time_ms",
      ]),
      clientSource:
        json["client_source"] != null
          ? decodeString(json["client_source"], path, "client_source")
          : json["client_source"],
      clientTraceTag:
        json["client_trace_tag"] != null
          ? decodeString(json["client_trace_tag"], path, "client_trace_tag")
          : json["client_trace_tag"],
      columnsAccessed: decodeList(
        json["columns_accessed"],
        path,
        "columns_accessed",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      completedAt: decodeDateTime(json["completed_at"], path, "completed_at"),
      cpuTimeMs:
        json["cpu_time_ms"] != null
          ? decodeInteger(json["cpu_time_ms"], path, "cpu_time_ms")
          : json["cpu_time_ms"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      event: decodeMap(json["event"], path, "event", (entry: any) => entry),
      failureMessage:
        json["failure_message"] != null
          ? decodeString(json["failure_message"], path, "failure_message")
          : json["failure_message"],
      inputBytes:
        json["input_bytes"] != null
          ? decodeInteger(json["input_bytes"], path, "input_bytes")
          : json["input_bytes"],
      inputRows:
        json["input_rows"] != null
          ? decodeInteger(json["input_rows"], path, "input_rows")
          : json["input_rows"],
      outputBytes:
        json["output_bytes"] != null
          ? decodeInteger(json["output_bytes"], path, "output_bytes")
          : json["output_bytes"],
      outputRows:
        json["output_rows"] != null
          ? decodeInteger(json["output_rows"], path, "output_rows")
          : json["output_rows"],
      peakMemoryBytes:
        json["peak_memory_bytes"] != null
          ? decodeInteger(json["peak_memory_bytes"], path, "peak_memory_bytes")
          : json["peak_memory_bytes"],
      queryId: decodeString(json["query_id"], path, "query_id"),
      queryState: decodeString(json["query_state"], path, "query_state"),
      queryType:
        json["query_type"] != null
          ? decodeString(json["query_type"], path, "query_type")
          : json["query_type"],
      queuedTimeMs:
        json["queued_time_ms"] != null
          ? decodeInteger(json["queued_time_ms"], path, "queued_time_ms")
          : json["queued_time_ms"],
      sql: decodeString(json["sql"], path, "sql"),
      sqlFingerprint: decodeString(json["sql_fingerprint"], path, "sql_fingerprint"),
      sqlTruncated: decodeBoolean(json["sql_truncated"], path, "sql_truncated"),
      tablesTouched: decodeList(
        json["tables_touched"],
        path,
        "tables_touched",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      updateType:
        json["update_type"] != null
          ? decodeString(json["update_type"], path, "update_type")
          : json["update_type"],
      wallTimeMs:
        json["wall_time_ms"] != null
          ? decodeInteger(json["wall_time_ms"], path, "wall_time_ms")
          : json["wall_time_ms"],
    };
  },

  serialize(value: TrinoQueryCompletedLog): any {
    return {
      ...extraProperties(value, [
        "clientSource",
        "clientTraceTag",
        "columnsAccessed",
        "completedAt",
        "cpuTimeMs",
        "createdAt",
        "dataDockId",
        "errorCode",
        "event",
        "failureMessage",
        "inputBytes",
        "inputRows",
        "outputBytes",
        "outputRows",
        "peakMemoryBytes",
        "queryId",
        "queryState",
        "queryType",
        "queuedTimeMs",
        "sql",
        "sqlFingerprint",
        "sqlTruncated",
        "tablesTouched",
        "updateType",
        "wallTimeMs",
      ]),
      client_source: value.clientSource,
      client_trace_tag: value.clientTraceTag,
      columns_accessed: value.columnsAccessed,
      completed_at: value.completedAt,
      cpu_time_ms: value.cpuTimeMs,
      created_at: value.createdAt,
      data_dock_id: value.dataDockId,
      error_code: value.errorCode,
      event: value.event,
      failure_message: value.failureMessage,
      input_bytes: value.inputBytes,
      input_rows: value.inputRows,
      output_bytes: value.outputBytes,
      output_rows: value.outputRows,
      peak_memory_bytes: value.peakMemoryBytes,
      query_id: value.queryId,
      query_state: value.queryState,
      query_type: value.queryType,
      queued_time_ms: value.queuedTimeMs,
      sql: value.sql,
      sql_fingerprint: value.sqlFingerprint,
      sql_truncated: value.sqlTruncated,
      tables_touched: value.tablesTouched,
      update_type: value.updateType,
      wall_time_ms: value.wallTimeMs,
    };
  },
};
