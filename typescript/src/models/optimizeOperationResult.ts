// this file is @generated
import { extraProperties } from "../json.js";
/** One operation (compaction, expiry, orphan removal, analyze) on one table. */
export interface OptimizeOperationResult {
  durationMs: number;
  error?: string | null | undefined;
  name: string;
  /** `ok`, `failed` or `skipped`. */
  status: string;
}

/** Converts `OptimizeOperationResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptimizeOperationResultSerializer = {
  parse(json: any): OptimizeOperationResult {
    return {
      ...extraProperties(json, ["duration_ms", "error", "name", "status"]),
      durationMs: json["duration_ms"],
      error: json["error"],
      name: json["name"],
      status: json["status"],
    };
  },

  serialize(value: OptimizeOperationResult): any {
    return {
      ...extraProperties(value, ["durationMs", "error", "name", "status"]),
      duration_ms: value.durationMs,
      error: value.error,
      name: value.name,
      status: value.status,
    };
  },
};
