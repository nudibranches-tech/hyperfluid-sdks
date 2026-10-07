// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): PatchAirflowCrdRequestBody {
    return {
      ...extraProperties(json, [
        "config",
        "description",
        "egress",
        "node_tier",
        "runtime_image",
        "sleep_mode",
        "tags",
        "task_quota_max_pods",
        "triggerer_enabled",
      ]),
      config: json["config"],
      description: json["description"],
      egress:
        json["egress"] != null
          ? AirflowEgressRequestSerializer.parse(json["egress"])
          : json["egress"],
      nodeTier:
        json["node_tier"] != null
          ? AirflowNodeTierSerializer.parse(json["node_tier"])
          : json["node_tier"],
      runtimeImage: json["runtime_image"],
      sleepMode: json["sleep_mode"],
      tags: json["tags"],
      taskQuotaMaxPods: json["task_quota_max_pods"],
      triggererEnabled: json["triggerer_enabled"],
    };
  },

  serialize(value: PatchAirflowCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "config",
        "description",
        "egress",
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
