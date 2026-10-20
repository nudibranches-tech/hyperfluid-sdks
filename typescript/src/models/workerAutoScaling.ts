// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";

export interface WorkerAutoScaling {
  enabled?: boolean | undefined;
  maxReplicas?: number | undefined;
  minReplicas?: number | undefined;
  targetCpuUtilization?: number | undefined;
  targetMemoryUtilization?: number | null | undefined;
}

/** Converts `WorkerAutoScaling` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkerAutoScalingSerializer = {
  parse(json: any, path = "$"): WorkerAutoScaling {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enabled",
        "max_replicas",
        "min_replicas",
        "target_cpu_utilization",
        "target_memory_utilization",
      ]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      maxReplicas:
        json["max_replicas"] != null
          ? decodeInteger(json["max_replicas"], path, "max_replicas")
          : undefined,
      minReplicas:
        json["min_replicas"] != null
          ? decodeInteger(json["min_replicas"], path, "min_replicas")
          : undefined,
      targetCpuUtilization:
        json["target_cpu_utilization"] != null
          ? decodeInteger(json["target_cpu_utilization"], path, "target_cpu_utilization")
          : undefined,
      targetMemoryUtilization:
        json["target_memory_utilization"] != null
          ? decodeInteger(
              json["target_memory_utilization"],
              path,
              "target_memory_utilization"
            )
          : json["target_memory_utilization"],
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
