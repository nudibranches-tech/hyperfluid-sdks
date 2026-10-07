// this file is @generated
import { extraProperties } from "../json.js";

export interface WorkerAutoScalingResponse {
  enabled: boolean;
  maxReplicas: number;
  minReplicas: number;
  targetCpuUtilization: number;
  targetMemoryUtilization?: number | null | undefined;
}

/** Converts `WorkerAutoScalingResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkerAutoScalingResponseSerializer = {
  parse(json: any): WorkerAutoScalingResponse {
    return {
      ...extraProperties(json, [
        "enabled",
        "max_replicas",
        "min_replicas",
        "target_cpu_utilization",
        "target_memory_utilization",
      ]),
      enabled: json["enabled"],
      maxReplicas: json["max_replicas"],
      minReplicas: json["min_replicas"],
      targetCpuUtilization: json["target_cpu_utilization"],
      targetMemoryUtilization: json["target_memory_utilization"],
    };
  },

  serialize(value: WorkerAutoScalingResponse): any {
    return {
      ...extraProperties(value, [
        "enabled",
        "maxReplicas",
        "minReplicas",
        "targetCpuUtilization",
        "targetMemoryUtilization",
      ]),
      enabled: value.enabled,
      max_replicas: value.maxReplicas,
      min_replicas: value.minReplicas,
      target_cpu_utilization: value.targetCpuUtilization,
      target_memory_utilization: value.targetMemoryUtilization,
    };
  },
};
