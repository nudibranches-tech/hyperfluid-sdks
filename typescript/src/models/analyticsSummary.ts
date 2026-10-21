// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject } from "../decode.js";

export interface AnalyticsSummary {
  avgExecutionTimeMs?: number | null | undefined;
  avgPeakMemoryBytes?: number | null | undefined;
  failedQueries: number;
  p95ExecutionTimeMs?: number | null | undefined;
  successRate: number;
  successfulQueries: number;
  totalBytesScanned?: number | null | undefined;
  totalQueries: number;
}

/** Converts `AnalyticsSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const AnalyticsSummarySerializer = {
  parse(json: any, path = "$"): AnalyticsSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "avg_execution_time_ms",
        "avg_peak_memory_bytes",
        "failed_queries",
        "p95_execution_time_ms",
        "success_rate",
        "successful_queries",
        "total_bytes_scanned",
        "total_queries",
      ]),
      avgExecutionTimeMs:
        json["avg_execution_time_ms"] != null
          ? decodeNumber(json["avg_execution_time_ms"], path, "avg_execution_time_ms")
          : json["avg_execution_time_ms"],
      avgPeakMemoryBytes:
        json["avg_peak_memory_bytes"] != null
          ? decodeNumber(json["avg_peak_memory_bytes"], path, "avg_peak_memory_bytes")
          : json["avg_peak_memory_bytes"],
      failedQueries: decodeInteger(json["failed_queries"], path, "failed_queries"),
      p95ExecutionTimeMs:
        json["p95_execution_time_ms"] != null
          ? decodeNumber(json["p95_execution_time_ms"], path, "p95_execution_time_ms")
          : json["p95_execution_time_ms"],
      successRate: decodeNumber(json["success_rate"], path, "success_rate"),
      successfulQueries: decodeInteger(
        json["successful_queries"],
        path,
        "successful_queries"
      ),
      totalBytesScanned:
        json["total_bytes_scanned"] != null
          ? decodeInteger(json["total_bytes_scanned"], path, "total_bytes_scanned")
          : json["total_bytes_scanned"],
      totalQueries: decodeInteger(json["total_queries"], path, "total_queries"),
    };
  },

  serialize(value: AnalyticsSummary): any {
    return {
      ...extraProperties(value, [
        "avgExecutionTimeMs",
        "avgPeakMemoryBytes",
        "failedQueries",
        "p95ExecutionTimeMs",
        "successRate",
        "successfulQueries",
        "totalBytesScanned",
        "totalQueries",
      ]),
      avg_execution_time_ms: value.avgExecutionTimeMs,
      avg_peak_memory_bytes: value.avgPeakMemoryBytes,
      failed_queries: value.failedQueries,
      p95_execution_time_ms: value.p95ExecutionTimeMs,
      success_rate: value.successRate,
      successful_queries: value.successfulQueries,
      total_bytes_scanned: value.totalBytesScanned,
      total_queries: value.totalQueries,
    };
  },
};
