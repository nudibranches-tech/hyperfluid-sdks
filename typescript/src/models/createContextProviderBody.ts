// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Request to create a context provider. */
export interface CreateContextProviderBody {
  /** Configuration JSON based on provider type */
  config: unknown;
  enabled?: boolean | null | undefined;
  name: string;
  /** Provider type: "csv" or "http_api" */
  providerType: string;
  syncIntervalSeconds?: number | null | undefined;
}

/** Converts `CreateContextProviderBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateContextProviderBodySerializer = {
  parse(json: any, path = "$"): CreateContextProviderBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "enabled",
        "name",
        "provider_type",
        "sync_interval_seconds",
      ]),
      config: json["config"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      name: decodeString(json["name"], path, "name"),
      providerType: decodeString(json["provider_type"], path, "provider_type"),
      syncIntervalSeconds:
        json["sync_interval_seconds"] != null
          ? decodeInteger(json["sync_interval_seconds"], path, "sync_interval_seconds")
          : json["sync_interval_seconds"],
    };
  },

  serialize(value: CreateContextProviderBody): any {
    return {
      ...extraProperties(value, [
        "config",
        "enabled",
        "name",
        "providerType",
        "syncIntervalSeconds",
      ]),
      config: value.config,
      enabled: value.enabled,
      name: value.name,
      provider_type: value.providerType,
      sync_interval_seconds: value.syncIntervalSeconds,
    };
  },
};
