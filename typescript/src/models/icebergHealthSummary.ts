// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): IcebergHealthSummary {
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
      deleteFilesTotal: json["delete_files_total"],
      lastScan:
        json["last_scan"] != null
          ? IcebergHealthScanSerializer.parse(json["last_scan"])
          : json["last_scan"],
      newestMeasuredAt:
        json["newest_measured_at"] != null
          ? parseDateTime(json["newest_measured_at"])
          : json["newest_measured_at"],
      oldestMeasuredAt:
        json["oldest_measured_at"] != null
          ? parseDateTime(json["oldest_measured_at"])
          : json["oldest_measured_at"],
      reclaimableFiles: json["reclaimable_files"],
      smallFilesTotal: json["small_files_total"],
      tablesCritical: json["tables_critical"],
      tablesHealthy: json["tables_healthy"],
      tablesMeasured: json["tables_measured"],
      tablesNeedingAttentionOutOfScope: json["tables_needing_attention_out_of_scope"],
      tablesUnknown: json["tables_unknown"],
      tablesWarning: json["tables_warning"],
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
