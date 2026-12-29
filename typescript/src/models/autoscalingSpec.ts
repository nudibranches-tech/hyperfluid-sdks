// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type KafkaLagTrigger, KafkaLagTriggerSerializer } from "./kafkaLagTrigger.js";
/** Horizontal autoscaling of a container app. */
export interface AutoscalingSpec {
  kafka?: KafkaLagTrigger | null | undefined;
  /** Most replicas the autoscaler may run. The quota reserves this many. */
  maxReplicas: number;
  /**
   * Fewest replicas kept running. Absent means 1. `0` lets the app scale to zero when it
   * receives no HTTP traffic: the first request is then held while a replica starts.
   */
  minReplicas?: number | null | undefined;
  /**
   * Seconds without traffic before an app with `minReplicas: 0` is scaled to zero. Absent means
   * 300.
   */
  scaleToZeroAfterSeconds?: number | null | undefined;
  /**
   * Target average CPU use per replica, in percent of the vCPU sold to the
   * app (`resources.entitlement.cpu`).
   */
  targetCpuUtilization?: number | null | undefined;
  /** Target concurrent HTTP requests per replica. */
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
        "kafka",
        "maxReplicas",
        "minReplicas",
        "scaleToZeroAfterSeconds",
        "targetCpuUtilization",
        "targetHttpConcurrency",
        "targetMemoryUtilization",
      ]),
      kafka:
        json["kafka"] != null
          ? KafkaLagTriggerSerializer.parse(json["kafka"], decodePath(path, "kafka"))
          : json["kafka"],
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
        "kafka",
        "maxReplicas",
        "minReplicas",
        "scaleToZeroAfterSeconds",
        "targetCpuUtilization",
        "targetHttpConcurrency",
        "targetMemoryUtilization",
      ]),
      kafka:
        value.kafka != null
          ? KafkaLagTriggerSerializer.serialize(value.kafka)
          : value.kafka,
      maxReplicas: value.maxReplicas,
      minReplicas: value.minReplicas,
      scaleToZeroAfterSeconds: value.scaleToZeroAfterSeconds,
      targetCpuUtilization: value.targetCpuUtilization,
      targetHttpConcurrency: value.targetHttpConcurrency,
      targetMemoryUtilization: value.targetMemoryUtilization,
    };
  },
};
