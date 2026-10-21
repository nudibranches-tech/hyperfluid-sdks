// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface QueryHistoryEntry {
  analysisTimeMs?: number | null | undefined;
  bytesScanned?: number | null | undefined;
  cpuTimeMs?: number | null | undefined;
  createdAt: Date;
  dataDockId: string;
  errorMessage?: string | null | undefined;
  /**
   * The service account whose token actually executed this run, and which
   * Trino/OPA therefore authorized it as.
   *
   * Distinct from `user_id`, which is who the run is attributed to. For an
   * interactive run they are the same person and this is `None`. For a
   * scheduled run they differ by design (see ADR-0041): the query belongs
   * to its author, but it reads the data as the account assigned to it.
   * Recorded per run rather than derived from the schedule, because a
   * schedule's account can be reassigned and the audit question is about
   * the identity that held the token at run time.
   */
  executedAsServiceAccountId?: string | null | undefined;
  executionTimeMs?: number | null | undefined;
  id: string;
  organizationId: string;
  outputBytes?: number | null | undefined;
  outputRows?: number | null | undefined;
  peakMemoryBytes?: number | null | undefined;
  physicalInputBytes?: number | null | undefined;
  physicalInputRows?: number | null | undefined;
  planningTimeMs?: number | null | undefined;
  queuedTimeMs?: number | null | undefined;
  /**
   * The run's actual output — `{columns, rows, total_rows, truncated}` —
   * populated only for scheduled runs (`scheduled_query_id.is_some()`),
   * capped to `MAX_STORED_RESULT_ROWS`. `None` on every row returned by
   * `list()` (kept out of that query to stay light for the interactive
   * History tab); only a single-entry fetch selects it.
   */
  resultData?: unknown | undefined;
  rowsReturned?: number | null | undefined;
  savedQueryId?: string | null | undefined;
  /**
   * Set when a scheduler triggered this run, to the id of the saved query
   * whose `schedule` came due — `saved_query_id` alone cannot tell a
   * scheduled run from a user clicking Run on the same saved query.
   *
   * Reserved by the original SQL Runner design (PRD-001), which modelled a
   * scheduled query as its own entity. A schedule is a property of a saved
   * query instead, so this now points at that saved query rather than at a
   * separate row. Populated whenever a run is schedule-triggered — the
   * cron poller or an on-demand `run_saved_query` call — and `None` for
   * ordinary interactive runs.
   */
  scheduledQueryId?: string | null | undefined;
  sqlText: string;
  statementType?: string | null | undefined;
  status: string;
  trinoQueryId?: string | null | undefined;
  userId: string;
}

/** Converts `QueryHistoryEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryHistoryEntrySerializer = {
  parse(json: any, path = "$"): QueryHistoryEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "analysis_time_ms",
        "bytes_scanned",
        "cpu_time_ms",
        "created_at",
        "data_dock_id",
        "error_message",
        "executed_as_service_account_id",
        "execution_time_ms",
        "id",
        "organization_id",
        "output_bytes",
        "output_rows",
        "peak_memory_bytes",
        "physical_input_bytes",
        "physical_input_rows",
        "planning_time_ms",
        "queued_time_ms",
        "result_data",
        "rows_returned",
        "saved_query_id",
        "scheduled_query_id",
        "sql_text",
        "statement_type",
        "status",
        "trino_query_id",
        "user_id",
      ]),
      analysisTimeMs:
        json["analysis_time_ms"] != null
          ? decodeInteger(json["analysis_time_ms"], path, "analysis_time_ms")
          : json["analysis_time_ms"],
      bytesScanned:
        json["bytes_scanned"] != null
          ? decodeInteger(json["bytes_scanned"], path, "bytes_scanned")
          : json["bytes_scanned"],
      cpuTimeMs:
        json["cpu_time_ms"] != null
          ? decodeInteger(json["cpu_time_ms"], path, "cpu_time_ms")
          : json["cpu_time_ms"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      errorMessage:
        json["error_message"] != null
          ? decodeString(json["error_message"], path, "error_message")
          : json["error_message"],
      executedAsServiceAccountId:
        json["executed_as_service_account_id"] != null
          ? decodeString(
              json["executed_as_service_account_id"],
              path,
              "executed_as_service_account_id"
            )
          : json["executed_as_service_account_id"],
      executionTimeMs:
        json["execution_time_ms"] != null
          ? decodeInteger(json["execution_time_ms"], path, "execution_time_ms")
          : json["execution_time_ms"],
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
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
      physicalInputBytes:
        json["physical_input_bytes"] != null
          ? decodeInteger(json["physical_input_bytes"], path, "physical_input_bytes")
          : json["physical_input_bytes"],
      physicalInputRows:
        json["physical_input_rows"] != null
          ? decodeInteger(json["physical_input_rows"], path, "physical_input_rows")
          : json["physical_input_rows"],
      planningTimeMs:
        json["planning_time_ms"] != null
          ? decodeInteger(json["planning_time_ms"], path, "planning_time_ms")
          : json["planning_time_ms"],
      queuedTimeMs:
        json["queued_time_ms"] != null
          ? decodeInteger(json["queued_time_ms"], path, "queued_time_ms")
          : json["queued_time_ms"],
      resultData: json["result_data"],
      rowsReturned:
        json["rows_returned"] != null
          ? decodeInteger(json["rows_returned"], path, "rows_returned")
          : json["rows_returned"],
      savedQueryId:
        json["saved_query_id"] != null
          ? decodeString(json["saved_query_id"], path, "saved_query_id")
          : json["saved_query_id"],
      scheduledQueryId:
        json["scheduled_query_id"] != null
          ? decodeString(json["scheduled_query_id"], path, "scheduled_query_id")
          : json["scheduled_query_id"],
      sqlText: decodeString(json["sql_text"], path, "sql_text"),
      statementType:
        json["statement_type"] != null
          ? decodeString(json["statement_type"], path, "statement_type")
          : json["statement_type"],
      status: decodeString(json["status"], path, "status"),
      trinoQueryId:
        json["trino_query_id"] != null
          ? decodeString(json["trino_query_id"], path, "trino_query_id")
          : json["trino_query_id"],
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: QueryHistoryEntry): any {
    return {
      ...extraProperties(value, [
        "analysisTimeMs",
        "bytesScanned",
        "cpuTimeMs",
        "createdAt",
        "dataDockId",
        "errorMessage",
        "executedAsServiceAccountId",
        "executionTimeMs",
        "id",
        "organizationId",
        "outputBytes",
        "outputRows",
        "peakMemoryBytes",
        "physicalInputBytes",
        "physicalInputRows",
        "planningTimeMs",
        "queuedTimeMs",
        "resultData",
        "rowsReturned",
        "savedQueryId",
        "scheduledQueryId",
        "sqlText",
        "statementType",
        "status",
        "trinoQueryId",
        "userId",
      ]),
      analysis_time_ms: value.analysisTimeMs,
      bytes_scanned: value.bytesScanned,
      cpu_time_ms: value.cpuTimeMs,
      created_at: value.createdAt,
      data_dock_id: value.dataDockId,
      error_message: value.errorMessage,
      executed_as_service_account_id: value.executedAsServiceAccountId,
      execution_time_ms: value.executionTimeMs,
      id: value.id,
      organization_id: value.organizationId,
      output_bytes: value.outputBytes,
      output_rows: value.outputRows,
      peak_memory_bytes: value.peakMemoryBytes,
      physical_input_bytes: value.physicalInputBytes,
      physical_input_rows: value.physicalInputRows,
      planning_time_ms: value.planningTimeMs,
      queued_time_ms: value.queuedTimeMs,
      result_data: value.resultData,
      rows_returned: value.rowsReturned,
      saved_query_id: value.savedQueryId,
      scheduled_query_id: value.scheduledQueryId,
      sql_text: value.sqlText,
      statement_type: value.statementType,
      status: value.status,
      trino_query_id: value.trinoQueryId,
      user_id: value.userId,
    };
  },
};
