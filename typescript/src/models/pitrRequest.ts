// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/** Opt in to point-in-time recovery, and choose how tight it is. */
export interface PitrRequest {
  /**
   * Seconds between forced WAL segment switches. Absent takes the platform's recommended
   * interval.
   */
  archiveIntervalSeconds?: number | null | undefined;
  /** Keep a bounded recovery point objective. */
  enabled: boolean;
}

/** Converts `PitrRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PitrRequestSerializer = {
  parse(json: any, path = "$"): PitrRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["archive_interval_seconds", "enabled"]),
      archiveIntervalSeconds:
        json["archive_interval_seconds"] != null
          ? decodeInteger(
              json["archive_interval_seconds"],
              path,
              "archive_interval_seconds"
            )
          : json["archive_interval_seconds"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
    };
  },

  serialize(value: PitrRequest): any {
    return {
      ...extraProperties(value, ["archiveIntervalSeconds", "enabled"]),
      archive_interval_seconds: value.archiveIntervalSeconds,
      enabled: value.enabled,
    };
  },
};
