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

export interface PatchAirflowCrdRequestBody {
  /**
   * Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map
   * clears them. Platform-owned keys are refused with a 400 listing them.
   */
  config?: { [key: string]: string } | null | undefined;
  /** Optional description (DB-only, not stored in the CRD). */
  description?: string | null | undefined;
  egress?: AirflowEgressRequest | null | undefined;
  /**
   * The `generation` of the `GET .../crd` the egress form was filled from.
   * With `egress`, the `PATCH` is refused with `409` (`fields:
   * ["AIRFLOW_EGRESS_CHANGED"]`) when the environment's spec changed since,
   * so a stale form never re-adds what someone else just removed. Ignored
   * without `egress`; omitted = no check.
   */
  egressGeneration?: number | null | undefined;
  nodeTier?: AirflowNodeTier | null | undefined;
  /**
   * Override the platform Airflow runtime image. Omitted = unchanged;
   * `null` (or an empty string) clears the pin back to the platform default.
   */
  runtimeImage?: string | null | undefined;
  /** Sleep mode: scale all components to 0. */
  sleepMode?: boolean | null | undefined;
  /** User-defined tags (DB-only, not stored in the CRD). */
  tags?: string[] | null | undefined;
  /**
   * Replace the task namespace's `count/pods` ceiling. Omitted = unchanged;
   * `0` clears it back to the platform default.
   */
  taskQuotaMaxPods?: number | null | undefined;
  /** Deferrable-operator (triggerer) support. */
  triggererEnabled?: boolean | null | undefined;
}

/** Converts `PatchAirflowCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchAirflowCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchAirflowCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "description",
        "egress",
        "egress_generation",
        "node_tier",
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
      egressGeneration:
        json["egress_generation"] != null
          ? decodeInteger(json["egress_generation"], path, "egress_generation")
          : json["egress_generation"],
      nodeTier:
        json["node_tier"] != null
          ? AirflowNodeTierSerializer.parse(
              json["node_tier"],
              decodePath(path, "node_tier")
            )
          : json["node_tier"],
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      sleepMode:
        json["sleep_mode"] != null
          ? decodeBoolean(json["sleep_mode"], path, "sleep_mode")
          : json["sleep_mode"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
      taskQuotaMaxPods:
        json["task_quota_max_pods"] != null
          ? decodeInteger(json["task_quota_max_pods"], path, "task_quota_max_pods")
          : json["task_quota_max_pods"],
      triggererEnabled:
        json["triggerer_enabled"] != null
          ? decodeBoolean(json["triggerer_enabled"], path, "triggerer_enabled")
          : json["triggerer_enabled"],
    };
  },

  serialize(value: PatchAirflowCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "config",
        "description",
        "egress",
        "egressGeneration",
        "nodeTier",
        "runtimeImage",
        "sleepMode",
        "tags",
        "taskQuotaMaxPods",
        "triggererEnabled",
      ]),
      config: value.config,
      description: value.description,
      egress:
        value.egress != null
          ? AirflowEgressRequestSerializer.serialize(value.egress)
          : value.egress,
      egress_generation: value.egressGeneration,
      node_tier:
        value.nodeTier != null
          ? AirflowNodeTierSerializer.serialize(value.nodeTier)
          : value.nodeTier,
      runtime_image: value.runtimeImage,
      sleep_mode: value.sleepMode,
      tags: value.tags,
      task_quota_max_pods: value.taskQuotaMaxPods,
      triggerer_enabled: value.triggererEnabled,
    };
  },
};
