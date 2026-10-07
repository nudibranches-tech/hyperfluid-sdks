// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ModelResources {
    return {
      ...extraProperties(json, ["cpu", "gpu", "memory"]),
      cpu: json["cpu"],
      gpu: json["gpu"],
      memory: json["memory"],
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
