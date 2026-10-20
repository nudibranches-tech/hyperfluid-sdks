// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";

export interface WorkerAutoScalingResponse {
  enabled: boolean;
  maxReplicas: number;
  minReplicas: number;
  targetCpuUtilization: number;
  targetMemoryUtilization?: number | null | undefined;
}

/** Converts `WorkerAutoScalingResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkerAutoScalingResponseSerializer = {
  parse(json: any, path = "$"): WorkerAutoScalingResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enabled",
        "max_replicas",
        "min_replicas",
        "target_cpu_utilization",
        "target_memory_utilization",
      ]),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      maxReplicas: decodeInteger(json["max_replicas"], path, "max_replicas"),
      minReplicas: decodeInteger(json["min_replicas"], path, "min_replicas"),
      targetCpuUtilization: decodeInteger(
        json["target_cpu_utilization"],
        path,
        "target_cpu_utilization"
      ),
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
