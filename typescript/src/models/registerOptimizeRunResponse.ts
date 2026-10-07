// this file is @generated
import { extraProperties } from "../json.js";
/**
 * What the runner needs back to do its job: which run it owns, and the
 * snapshot each table was last left optimized at (the `skip_unchanged`
 * comparison basis).
 */
export interface RegisterOptimizeRunResponse {
  /**
   * Fully qualified table name (`catalog.schema.table`, exactly as the run
   * reports it in `table_results`) → the snapshot id the most recent run
   * that finished that table left it at. Empty when `skip_unchanged` is off,
   * or when no run has finished a table yet.
   */
  previousSnapshots: { [key: string]: string };
  runId: string;
}

/** Converts `RegisterOptimizeRunResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterOptimizeRunResponseSerializer = {
  parse(json: any): RegisterOptimizeRunResponse {
    return {
      ...extraProperties(json, ["previous_snapshots", "run_id"]),
      previousSnapshots: json["previous_snapshots"],
      runId: json["run_id"],
    };
  },

  serialize(value: RegisterOptimizeRunResponse): any {
    return {
      ...extraProperties(value, ["previousSnapshots", "runId"]),
      previous_snapshots: value.previousSnapshots,
      run_id: value.runId,
    };
  },
};
