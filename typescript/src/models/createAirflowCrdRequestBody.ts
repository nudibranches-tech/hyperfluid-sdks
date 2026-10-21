// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AirflowEgressRequest,
  AirflowEgressRequestSerializer,
} from "./airflowEgressRequest.js";
import { type AirflowNodeTier, AirflowNodeTierSerializer } from "./airflowNodeTier.js";

export interface CreateAirflowCrdRequestBody {
  /**
   * `airflow.cfg` overrides as `section.key` → value (rendered as
   * `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth,
   * execution API, database, remote logging, secrets backend — are refused
   * with a 400 listing them.
   */
  config?: { [key: string]: string } | null | undefined;
  /**
   * Name of an existing bucket (in the Harbor namespace) to use for DAG
   * delivery. When omitted, the operator provisions a dedicated HFBucket
   * `{name}-airflow` (ADR-0021 §1).
   */
  dagBucketRef?: string | null | undefined;
  /** Optional description (DB-only, not stored in the CRD). */
  description?: string | null | undefined;
  egress?: AirflowEgressRequest | null | undefined;
  /** Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. */
  name: string;
  nodeTier?: AirflowNodeTier | undefined;
  /**
   * Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
   * Airflow's metadata DB. When omitted, the operator provisions a dedicated
   * `ManagedPostgreSQL`.
   */
  postgresRef?: string | null | undefined;
  /**
   * Override the platform Airflow runtime image. When omitted, the
   * operator-default image is used.
   */
  runtimeImage?: string | null | undefined;
  /** Sleep mode: scale all components to 0 (schedules stop firing). */
  sleepMode?: boolean | undefined;
  /** User-defined tags (DB-only, not stored in the CRD). */
  tags?: string[] | undefined;
  /**
   * `count/pods` ceiling for the environment's task namespace. Omitted or
   * `0` leaves the platform default in charge (nothing is persisted).
   */
  taskQuotaMaxPods?: number | null | undefined;
  /**
   * Deferrable-operator (triggerer) support. Defaults to enabled
   * (ADR-0019 §2).
   */
  triggererEnabled?: boolean | undefined;
}

/** Converts `CreateAirflowCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAirflowCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateAirflowCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "dag_bucket_ref",
        "description",
        "egress",
        "name",
        "node_tier",
        "postgres_ref",
        "runtime_image",
        "sleep_mode",
        "tags",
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
      dagBucketRef:
        json["dag_bucket_ref"] != null
          ? decodeString(json["dag_bucket_ref"], path, "dag_bucket_ref")
          : json["dag_bucket_ref"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      egress:
        json["egress"] != null
          ? AirflowEgressRequestSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      name: decodeString(json["name"], path, "name"),
      nodeTier:
        json["node_tier"] != null
          ? AirflowNodeTierSerializer.parse(
              json["node_tier"],
              decodePath(path, "node_tier")
            )
          : undefined,
      postgresRef:
        json["postgres_ref"] != null
          ? decodeString(json["postgres_ref"], path, "postgres_ref")
          : json["postgres_ref"],
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      sleepMode:
        json["sleep_mode"] != null
          ? decodeBoolean(json["sleep_mode"], path, "sleep_mode")
          : undefined,
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      taskQuotaMaxPods:
        json["task_quota_max_pods"] != null
          ? decodeInteger(json["task_quota_max_pods"], path, "task_quota_max_pods")
          : json["task_quota_max_pods"],
      triggererEnabled:
        json["triggerer_enabled"] != null
          ? decodeBoolean(json["triggerer_enabled"], path, "triggerer_enabled")
          : undefined,
    };
  },

  serialize(value: CreateAirflowCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "config",
        "dagBucketRef",
        "description",
        "egress",
        "name",
        "nodeTier",
        "postgresRef",
        "runtimeImage",
        "sleepMode",
        "tags",
        "taskQuotaMaxPods",
        "triggererEnabled",
      ]),
      config: value.config,
      dag_bucket_ref: value.dagBucketRef,
      description: value.description,
      egress:
        value.egress != null
          ? AirflowEgressRequestSerializer.serialize(value.egress)
          : value.egress,
      name: value.name,
      node_tier:
        value.nodeTier != null
          ? AirflowNodeTierSerializer.serialize(value.nodeTier)
          : undefined,
      postgres_ref: value.postgresRef,
      runtime_image: value.runtimeImage,
      sleep_mode: value.sleepMode,
      tags: value.tags,
      task_quota_max_pods: value.taskQuotaMaxPods,
      triggerer_enabled: value.triggererEnabled,
    };
  },
};
