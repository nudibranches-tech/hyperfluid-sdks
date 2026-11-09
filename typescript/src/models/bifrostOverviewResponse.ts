// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject, decodePath } from "../decode.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";

export interface BifrostOverviewResponse {
  distinctPrincipals: number;
  distinctTables: number;
  end: number;
  errorRate: number;
  p50DurationMs?: number | null | undefined;
  p95DurationMs?: number | null | undefined;
  p99DurationMs?: number | null | undefined;
  range: MetricsRange | (string & {});
  start: number;
  /**
   * `None` under the same empty-window rule as `total_rows`; also honestly
   * PARTIAL by construction — `bytes_scanned` is Trino-only (ADR-0022:
   * null on graphql/fts/vector paths), so a non-`None` value still
   * undercounts non-Trino consumption.
   */
  totalBytes?: number | null | undefined;
  totalQueries: number;
  /** `None` when the window has zero matching events. */
  totalRows?: number | null | undefined;
}

/** Converts `BifrostOverviewResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostOverviewResponseSerializer = {
  parse(json: any, path = "$"): BifrostOverviewResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "distinct_principals",
        "distinct_tables",
        "end",
        "error_rate",
        "p50_duration_ms",
        "p95_duration_ms",
        "p99_duration_ms",
        "range",
        "start",
        "total_bytes",
        "total_queries",
        "total_rows",
      ]),
      distinctPrincipals: decodeInteger(
        json["distinct_principals"],
        path,
        "distinct_principals"
      ),
      distinctTables: decodeInteger(json["distinct_tables"], path, "distinct_tables"),
      end: decodeInteger(json["end"], path, "end"),
      errorRate: decodeNumber(json["error_rate"], path, "error_rate"),
      p50DurationMs:
        json["p50_duration_ms"] != null
          ? decodeNumber(json["p50_duration_ms"], path, "p50_duration_ms")
          : json["p50_duration_ms"],
      p95DurationMs:
        json["p95_duration_ms"] != null
          ? decodeNumber(json["p95_duration_ms"], path, "p95_duration_ms")
          : json["p95_duration_ms"],
      p99DurationMs:
        json["p99_duration_ms"] != null
          ? decodeNumber(json["p99_duration_ms"], path, "p99_duration_ms")
          : json["p99_duration_ms"],
      range: MetricsRangeSerializer.parse(json["range"], decodePath(path, "range")),
      start: decodeInteger(json["start"], path, "start"),
      totalBytes:
        json["total_bytes"] != null
          ? decodeInteger(json["total_bytes"], path, "total_bytes")
          : json["total_bytes"],
      totalQueries: decodeInteger(json["total_queries"], path, "total_queries"),
      totalRows:
        json["total_rows"] != null
          ? decodeInteger(json["total_rows"], path, "total_rows")
          : json["total_rows"],
    };
  },

  serialize(value: BifrostOverviewResponse): any {
    return {
      ...extraProperties(value, [
        "distinctPrincipals",
        "distinctTables",
        "end",
        "errorRate",
        "p50DurationMs",
        "p95DurationMs",
        "p99DurationMs",
        "range",
        "start",
        "totalBytes",
        "totalQueries",
        "totalRows",
      ]),
      distinct_principals: value.distinctPrincipals,
      distinct_tables: value.distinctTables,
      end: value.end,
      error_rate: value.errorRate,
      p50_duration_ms: value.p50DurationMs,
      p95_duration_ms: value.p95DurationMs,
      p99_duration_ms: value.p99DurationMs,
      range: MetricsRangeSerializer.serialize(value.range),
      start: value.start,
      total_bytes: value.totalBytes,
      total_queries: value.totalQueries,
      total_rows: value.totalRows,
    };
  },
};
