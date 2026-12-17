// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateTrinoPipelineRequest,
  UpdateTrinoPipelineRequestSerializer,
} from "./updateTrinoPipelineRequest.js";
/** Trino pipelines: Markitdown, HephaistosPdfeed, Labelizer, Omnifeed. */
export interface UpdatePipelineConfigRequestTrinoVariant
  extends UpdateTrinoPipelineRequest {
  type: "trino";
}

/** Converts `UpdatePipelineConfigRequestTrinoVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestTrinoVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestTrinoVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "classification",
        "decision",
        "max_duration_minutes",
        "metadata_storage",
        "ocr_provider",
        "pipeline_type",
        "schedule",
        "source",
        "split_by_page",
      ]),
      ...pickProperties(UpdateTrinoPipelineRequestSerializer.parse(json, path), [
        "classification",
        "decision",
        "maxDurationMinutes",
        "metadataStorage",
        "ocrProvider",
        "pipelineType",
        "schedule",
        "source",
        "splitByPage",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "trino")
          : "trino",
    };
  },

  serialize(value: UpdatePipelineConfigRequestTrinoVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "classification",
        "decision",
        "maxDurationMinutes",
        "metadataStorage",
        "ocrProvider",
        "pipelineType",
        "schedule",
        "source",
        "splitByPage",
      ]),
      ...pickProperties(UpdateTrinoPipelineRequestSerializer.serialize(value), [
        "classification",
        "decision",
        "max_duration_minutes",
        "metadata_storage",
        "ocr_provider",
        "pipeline_type",
        "schedule",
        "source",
        "split_by_page",
      ]),
      type: value.type ?? "trino",
    };
  },
};
