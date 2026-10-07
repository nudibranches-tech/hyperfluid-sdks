// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Ceiling on the task namespace. `None` fields resolve to the platform
 * defaults.
 */
export interface NextflowTaskQuotaRequest {
  cpu?: string | null | undefined;
  maxPods?: number | null | undefined;
  memory?: string | null | undefined;
}

/** Converts `NextflowTaskQuotaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowTaskQuotaRequestSerializer = {
  parse(json: any): NextflowTaskQuotaRequest {
    return {
      ...extraProperties(json, ["cpu", "max_pods", "memory"]),
      cpu: json["cpu"],
      maxPods: json["max_pods"],
      memory: json["memory"],
    };
  },

  serialize(value: NextflowTaskQuotaRequest): any {
    return {
      ...extraProperties(value, ["cpu", "maxPods", "memory"]),
      cpu: value.cpu,
      max_pods: value.maxPods,
      memory: value.memory,
    };
  },
};
