// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DecisionServingConfig,
  DecisionServingConfigSerializer,
} from "./decisionServingConfig.js";
import { type SchedulingPolicy, SchedulingPolicySerializer } from "./schedulingPolicy.js";
/** Extra configuration for the model serving instance. */
export interface ModelConfig {
  decision?: DecisionServingConfig | null | undefined;
  /** Extra CLI arguments passed to the runtime */
  extraArgs?: string[] | undefined;
  /**
   * Container image override (decision and transcription servings). Absent means the
   * platform default, resolved at reconcile time and never written here,
   * so an image bump reaches existing servings.
   */
  image?: string | null | undefined;
  /** Maximum model context length (vLLM --max-model-len) */
  maxModelLen?: number | null | undefined;
  schedulingPolicy?: (SchedulingPolicy | (string & {})) | null | undefined;
  /** Served model name override */
  servedModelName?: string | null | undefined;
  /** Custom storage URI (e.g. s3:// or pvc://) */
  storageUri?: string | null | undefined;
}

/** Converts `ModelConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelConfigSerializer = {
  parse(json: any, path = "$"): ModelConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "decision",
        "extraArgs",
        "image",
        "maxModelLen",
        "schedulingPolicy",
        "servedModelName",
        "storageUri",
      ]),
      decision:
        json["decision"] != null
          ? DecisionServingConfigSerializer.parse(
              json["decision"],
              decodePath(path, "decision")
            )
          : json["decision"],
      extraArgs:
        json["extraArgs"] != null
          ? decodeList(
              json["extraArgs"],
              path,
              "extraArgs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      maxModelLen:
        json["maxModelLen"] != null
          ? decodeInteger(json["maxModelLen"], path, "maxModelLen")
          : json["maxModelLen"],
      schedulingPolicy:
        json["schedulingPolicy"] != null
          ? SchedulingPolicySerializer.parse(
              json["schedulingPolicy"],
              decodePath(path, "schedulingPolicy")
            )
          : json["schedulingPolicy"],
      servedModelName:
        json["servedModelName"] != null
          ? decodeString(json["servedModelName"], path, "servedModelName")
          : json["servedModelName"],
      storageUri:
        json["storageUri"] != null
          ? decodeString(json["storageUri"], path, "storageUri")
          : json["storageUri"],
    };
  },

  serialize(value: ModelConfig): any {
    return {
      ...extraProperties(value, [
        "decision",
        "extraArgs",
        "image",
        "maxModelLen",
        "schedulingPolicy",
        "servedModelName",
        "storageUri",
      ]),
      decision:
        value.decision != null
          ? DecisionServingConfigSerializer.serialize(value.decision)
          : value.decision,
      extraArgs: value.extraArgs,
      image: value.image,
      maxModelLen: value.maxModelLen,
      schedulingPolicy:
        value.schedulingPolicy != null
          ? SchedulingPolicySerializer.serialize(value.schedulingPolicy)
          : value.schedulingPolicy,
      servedModelName: value.servedModelName,
      storageUri: value.storageUri,
    };
  },
};
