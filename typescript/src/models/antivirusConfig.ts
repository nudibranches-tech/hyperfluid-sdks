// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** Antivirus scanning configuration. Disabled by default; ClamAV slot for future use. */
export interface AntivirusConfig {
  /** Enable AV scanning. Requires `endpoint` to be set. */
  enabled?: boolean | undefined;
  /** ClamAV clamd endpoint, e.g. `"tcp://clamav:3310"` or `"unix:///var/run/clamav/clamd.sock"`. */
  endpoint?: string | null | undefined;
  /**
   * S3 prefix for quarantined attachments.
   * Defaults to `"<destination_prefix>/quarantine/"` when not set.
   */
  quarantinePrefix?: string | null | undefined;
}

/** Converts `AntivirusConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const AntivirusConfigSerializer = {
  parse(json: any, path = "$"): AntivirusConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["enabled", "endpoint", "quarantine_prefix"]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      quarantinePrefix:
        json["quarantine_prefix"] != null
          ? decodeString(json["quarantine_prefix"], path, "quarantine_prefix")
          : json["quarantine_prefix"],
    };
  },

  serialize(value: AntivirusConfig): any {
    return {
      ...extraProperties(value, ["enabled", "endpoint", "quarantinePrefix"]),
      enabled: value.enabled,
      endpoint: value.endpoint,
      quarantine_prefix: value.quarantinePrefix,
    };
  },
};
