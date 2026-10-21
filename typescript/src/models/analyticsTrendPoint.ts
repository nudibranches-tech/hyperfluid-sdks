// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeNumber, decodeObject } from "../decode.js";

export interface AnalyticsTrendPoint {
  avgExecutionTimeMs?: number | null | undefined;
  bucket: Date;
  failedCount: number;
  queryCount: number;
}

/** Converts `AnalyticsTrendPoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const AnalyticsTrendPointSerializer = {
  parse(json: any, path = "$"): AnalyticsTrendPoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "avg_execution_time_ms",
        "bucket",
        "failed_count",
        "query_count",
      ]),
      avgExecutionTimeMs:
        json["avg_execution_time_ms"] != null
          ? decodeNumber(json["avg_execution_time_ms"], path, "avg_execution_time_ms")
          : json["avg_execution_time_ms"],
      bucket: decodeDateTime(json["bucket"], path, "bucket"),
      failedCount: decodeInteger(json["failed_count"], path, "failed_count"),
      queryCount: decodeInteger(json["query_count"], path, "query_count"),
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
