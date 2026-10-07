// this file is @generated
import { extraProperties } from "../json.js";
import { type ModelRuntime, ModelRuntimeSerializer } from "./modelRuntime.js";
import { type ModelType, ModelTypeSerializer } from "./modelType.js";

export interface CreateModelServingRequest {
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
  parse(json: any): CreateModelServingRequest {
    return {
      ...extraProperties(json, [
        "display_name",
        "gpu",
        "max_model_len",
        "memory",
        "model_id",
        "model_type",
        "runtime",
      ]),
      displayName: json["display_name"],
      gpu: json["gpu"],
      maxModelLen: json["max_model_len"],
      memory: json["memory"],
      modelId: json["model_id"],
      modelType: ModelTypeSerializer.parse(json["model_type"]),
      runtime: ModelRuntimeSerializer.parse(json["runtime"]),
    };
  },

  serialize(value: CreateModelServingRequest): any {
    return {
      ...extraProperties(value, [
        "displayName",
        "gpu",
        "maxModelLen",
        "memory",
        "modelId",
        "modelType",
        "runtime",
      ]),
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
