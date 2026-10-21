// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";

export interface PatchModelServingRequest {
  /**
   * Start (`true`) or stop (`false`) the workload (#3712).
   *
   * Stopping releases the GPUs and keeps the resource listed, inspectable
   * and deletable. Starting re-runs the FULL admission preflight — a
   * workload the platform stopped for going over budget cannot be started
   * back into that state by flipping a flag.
   */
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
