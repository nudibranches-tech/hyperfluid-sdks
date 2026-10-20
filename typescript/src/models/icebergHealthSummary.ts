// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type IcebergHealthScan,
  IcebergHealthScanSerializer,
} from "./icebergHealthScan.js";
/** The catalog at a glance. */
export interface IcebergHealthSummary {
  deleteFilesTotal: number;
  lastScan?: IcebergHealthScan | null | undefined;
  newestMeasuredAt?: Date | null | undefined;
  /** Oldest measurement in the set: how far behind the whole picture is. */
  oldestMeasuredAt?: Date | null | undefined;
  /**
   * Data files compaction could plausibly remove, summed over tables that
   * need it.
   */
  reclaimableFiles: number;
  /**
   * Small data files across the catalog — the raw size of the compaction
   * backlog.
   */
  smallFilesTotal: number;
  tablesCritical: number;
  tablesHealthy: number;
  tablesMeasured: number;
  /**
   * Tables that need attention and that the maintenance schedule does not
   * cover — work the nightly run will never do, however green it looks.
   */
  tablesNeedingAttentionOutOfScope: number;
  tablesUnknown: number;
  tablesWarning: number;
}

/** Converts `IcebergHealthSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergHealthSummarySerializer = {
  parse(json: any, path = "$"): IcebergHealthSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "delete_files_total",
        "last_scan",
        "newest_measured_at",
        "oldest_measured_at",
        "reclaimable_files",
        "small_files_total",
        "tables_critical",
        "tables_healthy",
        "tables_measured",
        "tables_needing_attention_out_of_scope",
        "tables_unknown",
        "tables_warning",
      ]),
      deleteFilesTotal: decodeInteger(
        json["delete_files_total"],
        path,
        "delete_files_total"
      ),
      lastScan:
        json["last_scan"] != null
          ? IcebergHealthScanSerializer.parse(
              json["last_scan"],
              decodePath(path, "last_scan")
            )
          : json["last_scan"],
      newestMeasuredAt:
        json["newest_measured_at"] != null
          ? decodeDateTime(json["newest_measured_at"], path, "newest_measured_at")
          : json["newest_measured_at"],
      oldestMeasuredAt:
        json["oldest_measured_at"] != null
          ? decodeDateTime(json["oldest_measured_at"], path, "oldest_measured_at")
          : json["oldest_measured_at"],
      reclaimableFiles: decodeInteger(
        json["reclaimable_files"],
        path,
        "reclaimable_files"
      ),
      smallFilesTotal: decodeInteger(
        json["small_files_total"],
        path,
        "small_files_total"
      ),
      tablesCritical: decodeInteger(json["tables_critical"], path, "tables_critical"),
      tablesHealthy: decodeInteger(json["tables_healthy"], path, "tables_healthy"),
      tablesMeasured: decodeInteger(json["tables_measured"], path, "tables_measured"),
      tablesNeedingAttentionOutOfScope: decodeInteger(
        json["tables_needing_attention_out_of_scope"],
        path,
        "tables_needing_attention_out_of_scope"
      ),
      tablesUnknown: decodeInteger(json["tables_unknown"], path, "tables_unknown"),
      tablesWarning: decodeInteger(json["tables_warning"], path, "tables_warning"),
    };
  },

  serialize(value: IcebergHealthSummary): any {
    return {
      ...extraProperties(value, [
        "deleteFilesTotal",
        "lastScan",
        "newestMeasuredAt",
        "oldestMeasuredAt",
        "reclaimableFiles",
        "smallFilesTotal",
        "tablesCritical",
        "tablesHealthy",
        "tablesMeasured",
        "tablesNeedingAttentionOutOfScope",
        "tablesUnknown",
        "tablesWarning",
      ]),
      delete_files_total: value.deleteFilesTotal,
      last_scan:
        value.lastScan != null
          ? IcebergHealthScanSerializer.serialize(value.lastScan)
          : value.lastScan,
      newest_measured_at: value.newestMeasuredAt,
      oldest_measured_at: value.oldestMeasuredAt,
      reclaimable_files: value.reclaimableFiles,
      small_files_total: value.smallFilesTotal,
      tables_critical: value.tablesCritical,
      tables_healthy: value.tablesHealthy,
      tables_measured: value.tablesMeasured,
      tables_needing_attention_out_of_scope: value.tablesNeedingAttentionOutOfScope,
      tables_unknown: value.tablesUnknown,
      tables_warning: value.tablesWarning,
    };
  },
};
