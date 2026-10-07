// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface AnalyticsTrendPoint {
  avgExecutionTimeMs?: number | null | undefined;
  bucket: Date;
  failedCount: number;
  queryCount: number;
}

/** Converts `AnalyticsTrendPoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const AnalyticsTrendPointSerializer = {
  parse(json: any): AnalyticsTrendPoint {
    return {
      ...extraProperties(json, [
        "avg_execution_time_ms",
        "bucket",
        "failed_count",
        "query_count",
      ]),
      avgExecutionTimeMs: json["avg_execution_time_ms"],
      bucket: parseDateTime(json["bucket"]),
      failedCount: json["failed_count"],
      queryCount: json["query_count"],
    };
  },

  serialize(value: AnalyticsTrendPoint): any {
    return {
      ...extraProperties(value, [
        "avgExecutionTimeMs",
        "bucket",
        "failedCount",
        "queryCount",
      ]),
      avg_execution_time_ms: value.avgExecutionTimeMs,
      bucket: value.bucket,
      failed_count: value.failedCount,
      query_count: value.queryCount,
    };
  },
};
