// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Aggregated statistics for a pipeline, derived from its run history. */
export interface PipelineStats {
  completedRuns: number;
  failedRuns: number;
  lastRunAt?: string | null | undefined;
  totalFailures: number;
  totalRuns: number;
}

/** Converts `PipelineStats` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineStatsSerializer = {
  parse(json: any, path = "$"): PipelineStats {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "completed_runs",
        "failed_runs",
        "last_run_at",
        "total_failures",
        "total_runs",
      ]),
      completedRuns: decodeInteger(json["completed_runs"], path, "completed_runs"),
      failedRuns: decodeInteger(json["failed_runs"], path, "failed_runs"),
      lastRunAt:
        json["last_run_at"] != null
          ? decodeString(json["last_run_at"], path, "last_run_at")
          : json["last_run_at"],
      totalFailures: decodeInteger(json["total_failures"], path, "total_failures"),
      totalRuns: decodeInteger(json["total_runs"], path, "total_runs"),
    };
  },

  serialize(value: PipelineStats): any {
    return {
      ...extraProperties(value, [
        "completedRuns",
        "failedRuns",
        "lastRunAt",
        "totalFailures",
        "totalRuns",
      ]),
      completed_runs: value.completedRuns,
      failed_runs: value.failedRuns,
      last_run_at: value.lastRunAt,
      total_failures: value.totalFailures,
      total_runs: value.totalRuns,
    };
  },
};
