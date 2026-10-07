// this file is @generated
import { extraProperties } from "../json.js";
import {
  type OptimizeRunMetrics,
  OptimizeRunMetricsSerializer,
} from "./optimizeRunMetrics.js";
import {
  type OptimizeTableResult,
  OptimizeTableResultSerializer,
} from "./optimizeTableResult.js";

export interface UpdateOptimizeRunStatusRequest {
  durationMs?: number | null | undefined;
  errors?: unknown[] | null | undefined;
  logs?: string[] | null | undefined;
  metrics?: OptimizeRunMetrics | null | undefined;
  status: string;
  tableResults?: OptimizeTableResult[] | null | undefined;
  tablesFailed?: number | null | undefined;
  tablesProcessed?: number | null | undefined;
  tablesSucceeded?: number | null | undefined;
}

/** Converts `UpdateOptimizeRunStatusRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateOptimizeRunStatusRequestSerializer = {
  parse(json: any): UpdateOptimizeRunStatusRequest {
    return {
      ...extraProperties(json, [
        "duration_ms",
        "errors",
        "logs",
        "metrics",
        "status",
        "table_results",
        "tables_failed",
        "tables_processed",
        "tables_succeeded",
      ]),
      durationMs: json["duration_ms"],
      errors: json["errors"],
      logs: json["logs"],
      metrics:
        json["metrics"] != null
          ? OptimizeRunMetricsSerializer.parse(json["metrics"])
          : json["metrics"],
      status: json["status"],
      tableResults:
        json["table_results"] != null
          ? json["table_results"].map((item: any) =>
              OptimizeTableResultSerializer.parse(item)
            )
          : json["table_results"],
      tablesFailed: json["tables_failed"],
      tablesProcessed: json["tables_processed"],
      tablesSucceeded: json["tables_succeeded"],
    };
  },

  serialize(value: UpdateOptimizeRunStatusRequest): any {
    return {
      ...extraProperties(value, [
        "durationMs",
        "errors",
        "logs",
        "metrics",
        "status",
        "tableResults",
        "tablesFailed",
        "tablesProcessed",
        "tablesSucceeded",
      ]),
      duration_ms: value.durationMs,
      errors: value.errors,
      logs: value.logs,
      metrics:
        value.metrics != null
          ? OptimizeRunMetricsSerializer.serialize(value.metrics)
          : value.metrics,
      status: value.status,
      table_results:
        value.tableResults != null
          ? value.tableResults.map((item: any) =>
              OptimizeTableResultSerializer.serialize(item)
            )
          : value.tableResults,
      tables_failed: value.tablesFailed,
      tables_processed: value.tablesProcessed,
      tables_succeeded: value.tablesSucceeded,
    };
  },
};
