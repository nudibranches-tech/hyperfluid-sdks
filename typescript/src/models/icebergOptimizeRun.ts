// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface IcebergOptimizeRun {
  completedAt?: Date | null | undefined;
  createdAt: Date;
  /** Wall-clock duration measured by the runner. */
  durationMs?: number | null | undefined;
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
   * this is the summary the runner chose to persist.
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
  /** Per-table results — see [`OptimizeTableResult`]. */
  tableResults?: unknown | undefined;
  tablesFailed?: number | null | undefined;
  tablesProcessed?: number | null | undefined;
  tablesSucceeded?: number | null | undefined;
  /** `scheduled` or `manual`. */
  triggerSource: string;
}

/** Converts `IcebergOptimizeRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergOptimizeRunSerializer = {
  parse(json: any): IcebergOptimizeRun {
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
          ? parseDateTime(json["completed_at"])
          : json["completed_at"],
      createdAt: parseDateTime(json["created_at"]),
      durationMs: json["duration_ms"],
      errorDetails: json["error_details"],
      finishedReason: json["finished_reason"],
      id: json["id"],
      jobName: json["job_name"],
      logOutput: json["log_output"],
      metrics: json["metrics"],
      namespace: json["namespace"],
      optimizeConfigId: json["optimize_config_id"],
      podName: json["pod_name"],
      startedAt: parseDateTime(json["started_at"]),
      status: json["status"],
      tableResults: json["table_results"],
      tablesFailed: json["tables_failed"],
      tablesProcessed: json["tables_processed"],
      tablesSucceeded: json["tables_succeeded"],
      triggerSource: json["trigger_source"],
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
