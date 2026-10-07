// this file is @generated
import { extraProperties } from "../json.js";
import {
  type OptimizeOperationResult,
  OptimizeOperationResultSerializer,
} from "./optimizeOperationResult.js";
/**
 * What one table looked like before and after its operations ran.
 *
 * Trino's `ALTER TABLE … EXECUTE optimize` reports nothing about what it did,
 * so these are measured by the runner from the table's own `$files` and
 * `$snapshots` metadata tables on either side of the operations. `None` means
 * the measurement itself failed — never zero, which would read as "nothing to
 * reclaim".
 */
export interface OptimizeTableResult {
  bytesAfter?: number | null | undefined;
  bytesBefore?: number | null | undefined;
  durationMs?: number | null | undefined;
  filesAfter?: number | null | undefined;
  filesBefore?: number | null | undefined;
  /**
   * The table's full physical layout as the run LEFT it, which is what the
   * health store is graded on. Absent for a skipped table (nothing was
   * measured) and for a report from a runner that predates the field, so an
   * older image degrades to "health is not refreshed by runs" rather than to
   * a wall of blank measurements.
   *
   * Opaque in the OpenAPI on purpose: it is transport from the runner into
   * the health store, and nothing in the console reads it off a run. The
   * typed shape the UI does read is `IcebergTableHealth`, from the health
   * routes.
   */
  layout?: { [key: string]: unknown } | null | undefined;
  operations: OptimizeOperationResult[];
  /**
   * Why the table was skipped (unchanged since last run, out of time budget,
   * excluded by pattern).
   */
  skipReason?: string | null | undefined;
  /**
   * Snapshot id current at the end of the table's run — the value the next
   * run compares against when `skip_unchanged` is on.
   */
  snapshotId?: string | null | undefined;
  snapshotsAfter?: number | null | undefined;
  snapshotsBefore?: number | null | undefined;
  /**
   * `pending` (in scope, not started), `running` (in flight), `ok`, `failed`
   * or `skipped`.
   */
  status: string;
  table: string;
}

/** Converts `OptimizeTableResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptimizeTableResultSerializer = {
  parse(json: any): OptimizeTableResult {
    return {
      ...extraProperties(json, [
        "bytes_after",
        "bytes_before",
        "duration_ms",
        "files_after",
        "files_before",
        "layout",
        "operations",
        "skip_reason",
        "snapshot_id",
        "snapshots_after",
        "snapshots_before",
        "status",
        "table",
      ]),
      bytesAfter: json["bytes_after"],
      bytesBefore: json["bytes_before"],
      durationMs: json["duration_ms"],
      filesAfter: json["files_after"],
      filesBefore: json["files_before"],
      layout: json["layout"],
      operations: json["operations"].map((item: any) =>
        OptimizeOperationResultSerializer.parse(item)
      ),
      skipReason: json["skip_reason"],
      snapshotId: json["snapshot_id"],
      snapshotsAfter: json["snapshots_after"],
      snapshotsBefore: json["snapshots_before"],
      status: json["status"],
      table: json["table"],
    };
  },

  serialize(value: OptimizeTableResult): any {
    return {
      ...extraProperties(value, [
        "bytesAfter",
        "bytesBefore",
        "durationMs",
        "filesAfter",
        "filesBefore",
        "layout",
        "operations",
        "skipReason",
        "snapshotId",
        "snapshotsAfter",
        "snapshotsBefore",
        "status",
        "table",
      ]),
      bytes_after: value.bytesAfter,
      bytes_before: value.bytesBefore,
      duration_ms: value.durationMs,
      files_after: value.filesAfter,
      files_before: value.filesBefore,
      layout: value.layout,
      operations: value.operations.map((item: any) =>
        OptimizeOperationResultSerializer.serialize(item)
      ),
      skip_reason: value.skipReason,
      snapshot_id: value.snapshotId,
      snapshots_after: value.snapshotsAfter,
      snapshots_before: value.snapshotsBefore,
      status: value.status,
      table: value.table,
    };
  },
};
