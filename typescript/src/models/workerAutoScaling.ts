// this file is @generated
import { extraProperties } from "../json.js";

export interface WorkerAutoScaling {
  enabled?: boolean | undefined;
  maxReplicas?: number | undefined;
  minReplicas?: number | undefined;
  targetCpuUtilization?: number | undefined;
  targetMemoryUtilization?: number | null | undefined;
}

/** Converts `WorkerAutoScaling` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkerAutoScalingSerializer = {
  parse(json: any): WorkerAutoScaling {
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

  serialize(value: WorkerAutoScaling): any {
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
