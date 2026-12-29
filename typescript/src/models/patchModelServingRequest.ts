// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";

export interface PatchModelServingRequest {
  /** Start (`true`) or stop (`false`) the workload. */
  enabled?: boolean | null | undefined;
  /** Target replica count for scaling */
  replicas?: number | null | undefined;
}

/** Converts `PatchModelServingRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchModelServingRequestSerializer = {
  parse(json: any, path = "$"): PatchModelServingRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["enabled", "replicas"]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
    };
  },

  serialize(value: PatchModelServingRequest): any {
    return {
      ...extraProperties(value, ["enabled", "replicas"]),
      enabled: value.enabled,
      replicas: value.replicas,
    };
  },
};
