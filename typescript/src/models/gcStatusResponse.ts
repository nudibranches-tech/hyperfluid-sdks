// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** GC schedule and last-run status for a harbor's registry. */
export interface GcStatusResponse {
  /**
   * Result of the most-recent GC job: `"WaitingForBackup"`,
   * `"WaitingForReadOnly"`, `"Running"`, `"Succeeded"`, or `"Failed"`. `null` until the first GC run is recorded.
   */
  lastGcResult?: string | null | undefined;
  /**
   * RFC3339 timestamp of the most-recent GC job's completion (or creation
   * time if still running). `null` until the first GC run completes.
   */
  lastGcTime?: string | null | undefined;
  /**
   * Active cron schedule (5-field). Falls back to `"0 3 * * *"` when not
   * set on the spec — matches the platform default.
   */
  schedule: string;
  /** Whether the daily GC CronJob is suspended. `false` when not set on the spec. */
  suspended: boolean;
}

/** Converts `GcStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GcStatusResponseSerializer = {
  parse(json: any, path = "$"): GcStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "last_gc_result",
        "last_gc_time",
        "schedule",
        "suspended",
      ]),
      lastGcResult:
        json["last_gc_result"] != null
          ? decodeString(json["last_gc_result"], path, "last_gc_result")
          : json["last_gc_result"],
      lastGcTime:
        json["last_gc_time"] != null
          ? decodeString(json["last_gc_time"], path, "last_gc_time")
          : json["last_gc_time"],
      schedule: decodeString(json["schedule"], path, "schedule"),
      suspended: decodeBoolean(json["suspended"], path, "suspended"),
    };
  },

  serialize(value: GcStatusResponse): any {
    return {
      ...extraProperties(value, ["lastGcResult", "lastGcTime", "schedule", "suspended"]),
      last_gc_result: value.lastGcResult,
      last_gc_time: value.lastGcTime,
      schedule: value.schedule,
      suspended: value.suspended,
    };
  },
};
