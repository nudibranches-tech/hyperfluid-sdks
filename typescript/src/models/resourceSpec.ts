// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** CPU / memory quantity for a single resource axis (e.g. "500m", "256Mi"). */
export interface ResourceSpec {
  /** CPU quantity (e.g. "250m", "1") */
  cpu?: string | null | undefined;
  /** Memory quantity (e.g. "128Mi", "1Gi") */
  memory?: string | null | undefined;
}

/** Converts `ResourceSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceSpecSerializer = {
  parse(json: any, path = "$"): ResourceSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu", "memory"]),
      cpu: json["cpu"] != null ? decodeString(json["cpu"], path, "cpu") : json["cpu"],
      memory:
        json["memory"] != null
          ? decodeString(json["memory"], path, "memory")
          : json["memory"],
    };
  },

  serialize(value: ResourceSpec): any {
    return {
      ...extraProperties(value, ["cpu", "memory"]),
      cpu: value.cpu,
      memory: value.memory,
    };
  },
};
