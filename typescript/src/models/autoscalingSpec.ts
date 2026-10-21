// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * Horizontal autoscaling of a ContainerApp, reconciled into a KEDA
 * `ScaledObject`.
 *
 * Every target is optional and resolved by the operator, never written here:
 * an app that names no metric scales on CPU at
 * `DEFAULT_TARGET_CPU_UTILIZATION`, and `minReplicas: 0` without an HTTP
 * target scales on `DEFAULT_TARGET_HTTP_CONCURRENCY`.
 */
export interface AutoscalingSpec {
  /** Most replicas the autoscaler may run. The quota reserves this many. */
  maxReplicas: number;
  /**
   * Fewest replicas kept running. Absent means 1. `0` lets the app scale to
   * zero when it receives no HTTP traffic: its routes then go through the
   * KEDA HTTP interceptor, which holds the first request while a replica
   * starts.
   */
  minReplicas?: number | null | undefined;
  /**
   * Seconds without traffic before an app with `minReplicas: 0` is scaled to
   * zero. Absent means KEDA's default, 300.
   */
  scaleToZeroAfterSeconds?: number | null | undefined;
  /**
   * Target average CPU use per replica, in percent of the vCPU sold to the
   * app (`resources.entitlement.cpu`).
   */
  targetCpuUtilization?: number | null | undefined;
  /**
   * Target concurrent HTTP requests per replica. Setting it routes the
   * app's traffic through the KEDA HTTP interceptor, which counts them.
   */
  targetHttpConcurrency?: number | null | undefined;
  /**
   * Target average memory use per replica, in percent of the memory sold to
   * the app (`resources.requests.memory`).
   */
  targetMemoryUtilization?: number | null | undefined;
}

/** Converts `AutoscalingSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const AutoscalingSpecSerializer = {
  parse(json: any, path = "$"): AutoscalingSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "maxReplicas",
        "minReplicas",
        "scaleToZeroAfterSeconds",
        "targetCpuUtilization",
        "targetHttpConcurrency",
        "targetMemoryUtilization",
      ]),
      maxReplicas: decodeInteger(json["maxReplicas"], path, "maxReplicas"),
      minReplicas:
        json["minReplicas"] != null
          ? decodeInteger(json["minReplicas"], path, "minReplicas")
          : json["minReplicas"],
      scaleToZeroAfterSeconds:
        json["scaleToZeroAfterSeconds"] != null
          ? decodeInteger(
              json["scaleToZeroAfterSeconds"],
              path,
              "scaleToZeroAfterSeconds"
            )
          : json["scaleToZeroAfterSeconds"],
      targetCpuUtilization:
        json["targetCpuUtilization"] != null
          ? decodeInteger(json["targetCpuUtilization"], path, "targetCpuUtilization")
          : json["targetCpuUtilization"],
      targetHttpConcurrency:
        json["targetHttpConcurrency"] != null
          ? decodeInteger(json["targetHttpConcurrency"], path, "targetHttpConcurrency")
          : json["targetHttpConcurrency"],
      targetMemoryUtilization:
        json["targetMemoryUtilization"] != null
          ? decodeInteger(
              json["targetMemoryUtilization"],
              path,
              "targetMemoryUtilization"
            )
          : json["targetMemoryUtilization"],
    };
  },

  serialize(value: AutoscalingSpec): any {
    return {
      ...extraProperties(value, [
        "maxReplicas",
        "minReplicas",
        "scaleToZeroAfterSeconds",
        "targetCpuUtilization",
        "targetHttpConcurrency",
        "targetMemoryUtilization",
      ]),
      maxReplicas: value.maxReplicas,
      minReplicas: value.minReplicas,
      scaleToZeroAfterSeconds: value.scaleToZeroAfterSeconds,
      targetCpuUtilization: value.targetCpuUtilization,
      targetHttpConcurrency: value.targetHttpConcurrency,
      targetMemoryUtilization: value.targetMemoryUtilization,
    };
  },
};
