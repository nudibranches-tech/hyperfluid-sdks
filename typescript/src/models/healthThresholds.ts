// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeNumber, decodeObject } from "../decode.js";
/**
 * What "too small", "too many deletes" and "too much history" currently mean
 * for this catalog.
 */
export interface HealthThresholds {
  /**
   * True when these came from the catalog's own maintenance schedule rather
   * than from the defaults.
   */
  fromSchedule: boolean;
  /**
   * Derived from the schedule's `compact_files.file_size_threshold`, or the
   * platform default when no schedule exists.
   */
  smallFileThresholdBytes: number;
  /** Derived from `expire_snapshots.retention_threshold`, in days. */
  snapshotRetentionDays: number;
}

/** Converts `HealthThresholds` values from (`parse`) and to (`serialize`) their JSON form. */
export const HealthThresholdsSerializer = {
  parse(json: any, path = "$"): HealthThresholds {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "from_schedule",
        "small_file_threshold_bytes",
        "snapshot_retention_days",
      ]),
      fromSchedule: decodeBoolean(json["from_schedule"], path, "from_schedule"),
      smallFileThresholdBytes: decodeInteger(
        json["small_file_threshold_bytes"],
        path,
        "small_file_threshold_bytes"
      ),
      snapshotRetentionDays: decodeNumber(
        json["snapshot_retention_days"],
        path,
        "snapshot_retention_days"
      ),
    };
  },

  serialize(value: HealthThresholds): any {
    return {
      ...extraProperties(value, [
        "fromSchedule",
        "smallFileThresholdBytes",
        "snapshotRetentionDays",
      ]),
      from_schedule: value.fromSchedule,
      small_file_threshold_bytes: value.smallFileThresholdBytes,
      snapshot_retention_days: value.snapshotRetentionDays,
    };
  },
};
