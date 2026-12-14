// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AirflowCrdStatusResponse,
  AirflowCrdStatusResponseSerializer,
} from "./airflowCrdStatusResponse.js";
import {
  type AirflowEgressRequest,
  AirflowEgressRequestSerializer,
} from "./airflowEgressRequest.js";
/**
 * The live `Airflow` CRD spec (source of truth in K8s), including fields the
 * DB does not cache (`sleep_mode`, the raw `dag_source` reference, egress,
 * config overrides, task quota) plus the operator-owned `status`.
 */
export interface AirflowCrdSpecResponse {
  /** `airflow.cfg` overrides (`section.key` → value); `None` = none set. */
  config?: { [key: string]: string } | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  /**
   * User-supplied bucket reference from `dag_source`, if any. `None` means
   * either "not yet resolved" or "controller-provisioned" — the resolved
   * name is available on the instance's `dag_bucket` (DB-cached status).
   */
  dagBucketRef?: string | null | undefined;
  egress?: AirflowEgressRequest | null | undefined;
  /**
   * The CR's `metadata.generation` this spec was read at. Send it back as
   * `egress_generation` on an egress `PATCH` to have it refused with a
   * `409` if the spec changed in between (C30).
   */
  generation?: number | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  postgresRef?: string | null | undefined;
  runtimeImage?: string | null | undefined;
  sleepMode: boolean;
  status: AirflowCrdStatusResponse;
  /** `count/pods` ceiling of the task namespace; `None` = platform default. */
  taskQuotaMaxPods?: number | null | undefined;
  triggererEnabled: boolean;
}

/** Converts `AirflowCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): AirflowCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "cpu_limit",
        "cpu_request",
        "dag_bucket_ref",
        "egress",
        "generation",
        "memory_limit",
        "memory_request",
        "postgres_ref",
        "runtime_image",
        "sleep_mode",
        "status",
        "task_quota_max_pods",
        "triggerer_enabled",
      ]),
      config:
        json["config"] != null
          ? decodeMap(
              json["config"],
              path,
              "config",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : json["config"],
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      dagBucketRef:
        json["dag_bucket_ref"] != null
          ? decodeString(json["dag_bucket_ref"], path, "dag_bucket_ref")
          : json["dag_bucket_ref"],
      egress:
        json["egress"] != null
          ? AirflowEgressRequestSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      generation:
        json["generation"] != null
          ? decodeInteger(json["generation"], path, "generation")
          : json["generation"],
      memoryLimit:
        json["memory_limit"] != null
          ? decodeString(json["memory_limit"], path, "memory_limit")
          : json["memory_limit"],
      memoryRequest:
        json["memory_request"] != null
          ? decodeString(json["memory_request"], path, "memory_request")
          : json["memory_request"],
      postgresRef:
        json["postgres_ref"] != null
          ? decodeString(json["postgres_ref"], path, "postgres_ref")
          : json["postgres_ref"],
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      sleepMode: decodeBoolean(json["sleep_mode"], path, "sleep_mode"),
      status: AirflowCrdStatusResponseSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      taskQuotaMaxPods:
        json["task_quota_max_pods"] != null
          ? decodeInteger(json["task_quota_max_pods"], path, "task_quota_max_pods")
          : json["task_quota_max_pods"],
      triggererEnabled: decodeBoolean(
        json["triggerer_enabled"],
        path,
        "triggerer_enabled"
      ),
    };
  },

  serialize(value: AirflowCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "config",
        "cpuLimit",
        "cpuRequest",
        "dagBucketRef",
        "egress",
        "generation",
        "memoryLimit",
        "memoryRequest",
        "postgresRef",
        "runtimeImage",
        "sleepMode",
        "status",
        "taskQuotaMaxPods",
        "triggererEnabled",
      ]),
      config: value.config,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      dag_bucket_ref: value.dagBucketRef,
      egress:
        value.egress != null
          ? AirflowEgressRequestSerializer.serialize(value.egress)
          : value.egress,
      generation: value.generation,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      postgres_ref: value.postgresRef,
      runtime_image: value.runtimeImage,
      sleep_mode: value.sleepMode,
      status: AirflowCrdStatusResponseSerializer.serialize(value.status),
      task_quota_max_pods: value.taskQuotaMaxPods,
      triggerer_enabled: value.triggererEnabled,
    };
  },
};
