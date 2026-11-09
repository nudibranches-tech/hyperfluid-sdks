// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface IcebergOptimizeRun {
  completedAt?: Date | null | undefined;
  createdAt: Date;
  /** Wall-clock duration measured by the runner. */
  durationMs?: number | null | undefined;
  /**
   * Errors the runner reported. Always `null` in the history list; read the
   * run itself (`GET …/optimize/runs/{run_id}`) for it.
   */
  errorDetails?: unknown | undefined;
  /**
   * Set when the terminal status did not come from the runner itself (today:
   * the stuck-run reaper).
   */
  finishedReason?: string | null | undefined;
  id: string;
  jobName?: string | null | undefined;
  /**
   * Raw log lines the runner reported, newest last. The pod's full output
   * lives in the log store and is read through the run's `/logs` route;
   * this is the summary the runner chose to persist. Always `null` in the
   * history list; read the run itself for it.
   */
  logOutput?: string | null | undefined;
  /** Run-level outcome totals — see [`OptimizeRunMetrics`]. */
  metrics?: unknown | undefined;
  namespace?: string | null | undefined;
  optimizeConfigId: string;
  /**
   * Pod that executed the run, as it reported itself. Scopes the log query;
   * `None` means the run never got far enough to register.
   */
  podName?: string | null | undefined;
  startedAt: Date;
  status: string;
  /**
   * Per-table results — see [`OptimizeTableResult`]. Always `null` in the
   * history list; read the run itself for it.
   */
  tableResults?: unknown | undefined;
  tablesFailed?: number | null | undefined;
  tablesProcessed?: number | null | undefined;
  tablesSucceeded?: number | null | undefined;
  /** `scheduled` or `manual`. */
  triggerSource: string;
}

/** Converts `IcebergOptimizeRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergOptimizeRunSerializer = {
  parse(json: any, path = "$"): IcebergOptimizeRun {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "completed_at",
        "created_at",
        "duration_ms",
        "error_details",
        "finished_reason",
        "id",
        "job_name",
        "log_output",
        "metrics",
        "namespace",
        "optimize_config_id",
        "pod_name",
        "started_at",
        "status",
        "table_results",
        "tables_failed",
        "tables_processed",
        "tables_succeeded",
        "trigger_source",
      ]),
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      errorDetails: json["error_details"],
      finishedReason:
        json["finished_reason"] != null
          ? decodeString(json["finished_reason"], path, "finished_reason")
          : json["finished_reason"],
      id: decodeString(json["id"], path, "id"),
      jobName:
        json["job_name"] != null
          ? decodeString(json["job_name"], path, "job_name")
          : json["job_name"],
      logOutput:
        json["log_output"] != null
          ? decodeString(json["log_output"], path, "log_output")
          : json["log_output"],
      metrics: json["metrics"],
      namespace:
        json["namespace"] != null
          ? decodeString(json["namespace"], path, "namespace")
          : json["namespace"],
      optimizeConfigId: decodeString(
        json["optimize_config_id"],
        path,
        "optimize_config_id"
      ),
      podName:
        json["pod_name"] != null
          ? decodeString(json["pod_name"], path, "pod_name")
          : json["pod_name"],
      startedAt: decodeDateTime(json["started_at"], path, "started_at"),
      status: decodeString(json["status"], path, "status"),
      tableResults: json["table_results"],
      tablesFailed:
        json["tables_failed"] != null
          ? decodeInteger(json["tables_failed"], path, "tables_failed")
          : json["tables_failed"],
      tablesProcessed:
        json["tables_processed"] != null
          ? decodeInteger(json["tables_processed"], path, "tables_processed")
          : json["tables_processed"],
      tablesSucceeded:
        json["tables_succeeded"] != null
          ? decodeInteger(json["tables_succeeded"], path, "tables_succeeded")
          : json["tables_succeeded"],
      triggerSource: decodeString(json["trigger_source"], path, "trigger_source"),
    };
  },

  serialize(value: IcebergOptimizeRun): any {
    return {
      ...extraProperties(value, [
        "completedAt",
        "createdAt",
        "durationMs",
        "errorDetails",
        "finishedReason",
        "id",
        "jobName",
        "logOutput",
        "metrics",
        "namespace",
        "optimizeConfigId",
        "podName",
        "startedAt",
        "status",
        "tableResults",
        "tablesFailed",
        "tablesProcessed",
        "tablesSucceeded",
        "triggerSource",
      ]),
      completed_at: value.completedAt,
      created_at: value.createdAt,
      duration_ms: value.durationMs,
      error_details: value.errorDetails,
      finished_reason: value.finishedReason,
      id: value.id,
      job_name: value.jobName,
      log_output: value.logOutput,
      metrics: value.metrics,
      namespace: value.namespace,
      optimize_config_id: value.optimizeConfigId,
      pod_name: value.podName,
      started_at: value.startedAt,
      status: value.status,
      table_results: value.tableResults,
      tables_failed: value.tablesFailed,
      tables_processed: value.tablesProcessed,
      tables_succeeded: value.tablesSucceeded,
      trigger_source: value.triggerSource,
    };
  },
};
