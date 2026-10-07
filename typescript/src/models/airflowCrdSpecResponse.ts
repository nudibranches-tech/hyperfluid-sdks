// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AirflowCrdSpecResponse {
    return {
      ...extraProperties(json, [
        "config",
        "cpu_limit",
        "cpu_request",
        "dag_bucket_ref",
        "egress",
        "memory_limit",
        "memory_request",
        "postgres_ref",
        "runtime_image",
        "sleep_mode",
        "status",
        "task_quota_max_pods",
        "triggerer_enabled",
      ]),
      config: json["config"],
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      dagBucketRef: json["dag_bucket_ref"],
      egress:
        json["egress"] != null
          ? AirflowEgressRequestSerializer.parse(json["egress"])
          : json["egress"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      postgresRef: json["postgres_ref"],
      runtimeImage: json["runtime_image"],
      sleepMode: json["sleep_mode"],
      status: AirflowCrdStatusResponseSerializer.parse(json["status"]),
      taskQuotaMaxPods: json["task_quota_max_pods"],
      triggererEnabled: json["triggerer_enabled"],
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
