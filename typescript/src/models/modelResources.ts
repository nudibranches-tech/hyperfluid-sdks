// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Resource requests for the model serving instance. */
export interface ModelResources {
  /** CPU request (e.g. "2", "4") */
  cpu?: string | undefined;
  /** Number of GPUs (0 for CPU-only) */
  gpu?: number | undefined;
  /** Memory request (e.g. "8Gi", "16Gi") */
  memory?: string | undefined;
}

/** Converts `ModelResources` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelResourcesSerializer = {
  parse(json: any, path = "$"): ModelResources {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cpu", "gpu", "memory"]),
      cpu: json["cpu"] != null ? decodeString(json["cpu"], path, "cpu") : undefined,
      gpu: json["gpu"] != null ? decodeInteger(json["gpu"], path, "gpu") : undefined,
      memory:
        json["memory"] != null ? decodeString(json["memory"], path, "memory") : undefined,
    };
  },

  serialize(value: ModelResources): any {
    return {
      ...extraProperties(value, ["cpu", "gpu", "memory"]),
      cpu: value.cpu,
      gpu: value.gpu,
      memory: value.memory,
    };
  },
};
