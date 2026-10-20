// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Request to update a context provider. */
export interface UpdateContextProviderBody {
  config?: unknown | undefined;
  enabled?: boolean | null | undefined;
  name?: string | null | undefined;
  syncIntervalSeconds?: number | null | undefined;
}

/** Converts `UpdateContextProviderBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateContextProviderBodySerializer = {
  parse(json: any, path = "$"): UpdateContextProviderBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["config", "enabled", "name", "sync_interval_seconds"]),
      config: json["config"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      syncIntervalSeconds:
        json["sync_interval_seconds"] != null
          ? decodeInteger(json["sync_interval_seconds"], path, "sync_interval_seconds")
          : json["sync_interval_seconds"],
    };
  },

  serialize(value: UpdateContextProviderBody): any {
    return {
      ...extraProperties(value, ["config", "enabled", "name", "syncIntervalSeconds"]),
      config: value.config,
      enabled: value.enabled,
      name: value.name,
      sync_interval_seconds: value.syncIntervalSeconds,
    };
  },
};
