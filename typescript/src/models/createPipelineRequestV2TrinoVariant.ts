// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateTrinoPipelineRequest,
  CreateTrinoPipelineRequestSerializer,
} from "./createTrinoPipelineRequest.js";
/** Trino-based pipelines: Markitdown, HephaistosPdfeed, Labelizer */
export interface CreatePipelineRequestV2TrinoVariant extends CreateTrinoPipelineRequest {
  type: "trino";
}

/** Converts `CreatePipelineRequestV2TrinoVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2TrinoVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2TrinoVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "classification",
        "decision",
        "metadata_storage",
        "ocr_provider",
        "pipeline",
        "pipeline_type",
        "source",
        "split_by_page",
      ]),
      ...pickProperties(CreateTrinoPipelineRequestSerializer.parse(json, path), [
        "classification",
        "decision",
        "metadataStorage",
        "ocrProvider",
        "pipeline",
        "pipelineType",
        "source",
        "splitByPage",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "trino")
          : "trino",
    };
  },

  serialize(value: CreatePipelineRequestV2TrinoVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "classification",
        "decision",
        "metadataStorage",
        "ocrProvider",
        "pipeline",
        "pipelineType",
        "source",
        "splitByPage",
      ]),
      ...pickProperties(CreateTrinoPipelineRequestSerializer.serialize(value), [
        "classification",
        "decision",
        "metadata_storage",
        "ocr_provider",
        "pipeline",
        "pipeline_type",
        "source",
        "split_by_page",
      ]),
      type: value.type ?? "trino",
    };
  },
};
