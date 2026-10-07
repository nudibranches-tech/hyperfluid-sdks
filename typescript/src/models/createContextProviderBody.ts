// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CreateContextProviderBody {
    return {
      ...extraProperties(json, [
        "config",
        "enabled",
        "name",
        "provider_type",
        "sync_interval_seconds",
      ]),
      config: json["config"],
      enabled: json["enabled"],
      name: json["name"],
      providerType: json["provider_type"],
      syncIntervalSeconds: json["sync_interval_seconds"],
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
