// this file is @generated
import { extraProperties } from "../json.js";
/** Run-level totals across every table the run touched. */
export interface OptimizeRunMetrics {
  /** True when the run stopped starting tables because it hit its budget. */
  budgetExhausted: boolean;
  bytesAfter: number;
  bytesBefore: number;
  filesAfter: number;
  filesBefore: number;
  snapshotsAfter: number;
  snapshotsBefore: number;
  /**
   * Tables the run had to leave alone because a concurrent writer kept
   * winning the commit. Not failures — the next run tries them again.
   *
   * `#[serde(default)]` because a runner image that predates the field still
   * reports, and a missing count has to read as "none", not as a rejected
   * report that leaves the run stuck on `running`.
   */
  tablesConflicted?: number | undefined;
  /** Tables skipped because nothing changed since the last successful run. */
  tablesSkipped: number;
}

/** Converts `OptimizeRunMetrics` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptimizeRunMetricsSerializer = {
  parse(json: any): OptimizeRunMetrics {
    return {
      ...extraProperties(json, [
        "budget_exhausted",
        "bytes_after",
        "bytes_before",
        "files_after",
        "files_before",
        "snapshots_after",
        "snapshots_before",
        "tables_conflicted",
        "tables_skipped",
      ]),
      budgetExhausted: json["budget_exhausted"],
      bytesAfter: json["bytes_after"],
      bytesBefore: json["bytes_before"],
      filesAfter: json["files_after"],
      filesBefore: json["files_before"],
      snapshotsAfter: json["snapshots_after"],
      snapshotsBefore: json["snapshots_before"],
      tablesConflicted: json["tables_conflicted"],
      tablesSkipped: json["tables_skipped"],
    };
  },

  serialize(value: OptimizeRunMetrics): any {
    return {
      ...extraProperties(value, [
        "budgetExhausted",
        "bytesAfter",
        "bytesBefore",
        "filesAfter",
        "filesBefore",
        "snapshotsAfter",
        "snapshotsBefore",
        "tablesConflicted",
        "tablesSkipped",
      ]),
      budget_exhausted: value.budgetExhausted,
      bytes_after: value.bytesAfter,
      bytes_before: value.bytesBefore,
      files_after: value.filesAfter,
      files_before: value.filesBefore,
      snapshots_after: value.snapshotsAfter,
      snapshots_before: value.snapshotsBefore,
      tables_conflicted: value.tablesConflicted,
      tables_skipped: value.tablesSkipped,
    };
  },
};
