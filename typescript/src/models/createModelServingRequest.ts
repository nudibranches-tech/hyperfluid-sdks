// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DecisionServingConfig,
  DecisionServingConfigSerializer,
} from "./decisionServingConfig.js";
import { type ModelRuntime, ModelRuntimeSerializer } from "./modelRuntime.js";
import { type ModelType, ModelTypeSerializer } from "./modelType.js";

export interface CreateModelServingRequest {
  /**
   * CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent
   * requests 2 cores. A transcription model on CPU takes its thread count
   * from it.
   */
  cpu?: string | null | undefined;
  decision?: DecisionServingConfig | null | undefined;
  /** Human-readable display name */
  displayName: string;
  /** GPU count */
  gpu?: number | undefined;
  /** Maximum model context length (optional, for generation models) */
  maxModelLen?: number | null | undefined;
  /** Memory request (e.g. "8Gi") */
  memory?: string | undefined;
  /** Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct") */
  modelId: string;
  modelType: ModelType;
  runtime: ModelRuntime;
}

/** Converts `CreateModelServingRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateModelServingRequestSerializer = {
  parse(json: any, path = "$"): CreateModelServingRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cpu",
        "decision",
        "display_name",
        "gpu",
        "max_model_len",
        "memory",
        "model_id",
        "model_type",
        "runtime",
      ]),
      cpu: json["cpu"] != null ? decodeString(json["cpu"], path, "cpu") : json["cpu"],
      decision:
        json["decision"] != null
          ? DecisionServingConfigSerializer.parse(
              json["decision"],
              decodePath(path, "decision")
            )
          : json["decision"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      gpu: json["gpu"] != null ? decodeInteger(json["gpu"], path, "gpu") : undefined,
      maxModelLen:
        json["max_model_len"] != null
          ? decodeInteger(json["max_model_len"], path, "max_model_len")
          : json["max_model_len"],
      memory:
        json["memory"] != null ? decodeString(json["memory"], path, "memory") : undefined,
      modelId: decodeString(json["model_id"], path, "model_id"),
      modelType: ModelTypeSerializer.parse(
        json["model_type"],
        decodePath(path, "model_type")
      ),
      runtime: ModelRuntimeSerializer.parse(json["runtime"], decodePath(path, "runtime")),
    };
  },

  serialize(value: CreateModelServingRequest): any {
    return {
      ...extraProperties(value, [
        "cpu",
        "decision",
        "displayName",
        "gpu",
        "maxModelLen",
        "memory",
        "modelId",
        "modelType",
        "runtime",
      ]),
      cpu: value.cpu,
      decision:
        value.decision != null
          ? DecisionServingConfigSerializer.serialize(value.decision)
          : value.decision,
      display_name: value.displayName,
      gpu: value.gpu,
      max_model_len: value.maxModelLen,
      memory: value.memory,
      model_id: value.modelId,
      model_type: ModelTypeSerializer.serialize(value.modelType),
      runtime: ModelRuntimeSerializer.serialize(value.runtime),
    };
  },
};
