// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Rolling outcome of a catalog's maintenance, over the summary window.
 *
 * Everything here is derived from runs the console recorded, not from the
 * metrics store: the runner is a batch pod that is gone by the time anyone
 * looks, so its outcome numbers are reported to us and kept, rather than
 * scraped.
 */
export interface IcebergOptimizeSummary {
  /**
   * Median-free on purpose: the average is what a capacity conversation
   * uses, and a single run's outlier is visible in the history right below.
   */
  avgDurationMs?: number | null | undefined;
  /**
   * Storage the window's runs handed back, i.e. sum of `bytes_before -
   * bytes_after` over runs where both were measured. Can be negative:
   * compaction rewrites files and a run can legitimately end up larger.
   */
  bytesReclaimed: number;
  /** Files merged away, same basis as `bytes_reclaimed`. */
  filesRemoved: number;
  lastRunAt?: Date | null | undefined;
  lastRunStatus?: string | null | undefined;
  lastSuccessAt?: Date | null | undefined;
  runsFailed: number;
  /** Runs still in flight (or never terminated) at read time. */
  runsRunning: number;
  runsSucceeded: number;
  runsTotal: number;
  snapshotsExpired: number;
  tablesLastRun?: number | null | undefined;
  /** Length of the window these totals cover. */
  windowDays: number;
}

/** Converts `IcebergOptimizeSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergOptimizeSummarySerializer = {
  parse(json: any, path = "$"): IcebergOptimizeSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "avg_duration_ms",
        "bytes_reclaimed",
        "files_removed",
        "last_run_at",
        "last_run_status",
        "last_success_at",
        "runs_failed",
        "runs_running",
        "runs_succeeded",
        "runs_total",
        "snapshots_expired",
        "tables_last_run",
        "window_days",
      ]),
      avgDurationMs:
        json["avg_duration_ms"] != null
          ? decodeInteger(json["avg_duration_ms"], path, "avg_duration_ms")
          : json["avg_duration_ms"],
      bytesReclaimed: decodeInteger(json["bytes_reclaimed"], path, "bytes_reclaimed"),
      filesRemoved: decodeInteger(json["files_removed"], path, "files_removed"),
      lastRunAt:
        json["last_run_at"] != null
          ? decodeDateTime(json["last_run_at"], path, "last_run_at")
          : json["last_run_at"],
      lastRunStatus:
        json["last_run_status"] != null
          ? decodeString(json["last_run_status"], path, "last_run_status")
          : json["last_run_status"],
      lastSuccessAt:
        json["last_success_at"] != null
          ? decodeDateTime(json["last_success_at"], path, "last_success_at")
          : json["last_success_at"],
      runsFailed: decodeInteger(json["runs_failed"], path, "runs_failed"),
      runsRunning: decodeInteger(json["runs_running"], path, "runs_running"),
      runsSucceeded: decodeInteger(json["runs_succeeded"], path, "runs_succeeded"),
      runsTotal: decodeInteger(json["runs_total"], path, "runs_total"),
      snapshotsExpired: decodeInteger(
        json["snapshots_expired"],
        path,
        "snapshots_expired"
      ),
      tablesLastRun:
        json["tables_last_run"] != null
          ? decodeInteger(json["tables_last_run"], path, "tables_last_run")
          : json["tables_last_run"],
      windowDays: decodeInteger(json["window_days"], path, "window_days"),
    };
  },

  serialize(value: IcebergOptimizeSummary): any {
    return {
      ...extraProperties(value, [
        "avgDurationMs",
        "bytesReclaimed",
        "filesRemoved",
        "lastRunAt",
        "lastRunStatus",
        "lastSuccessAt",
        "runsFailed",
        "runsRunning",
        "runsSucceeded",
        "runsTotal",
        "snapshotsExpired",
        "tablesLastRun",
        "windowDays",
      ]),
      avg_duration_ms: value.avgDurationMs,
      bytes_reclaimed: value.bytesReclaimed,
      files_removed: value.filesRemoved,
      last_run_at: value.lastRunAt,
      last_run_status: value.lastRunStatus,
      last_success_at: value.lastSuccessAt,
      runs_failed: value.runsFailed,
      runs_running: value.runsRunning,
      runs_succeeded: value.runsSucceeded,
      runs_total: value.runsTotal,
      snapshots_expired: value.snapshotsExpired,
      tables_last_run: value.tablesLastRun,
      window_days: value.windowDays,
    };
  },
};
