// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import {
  type CreatePageSplitterPipelineRequest,
  CreatePageSplitterPipelineRequestSerializer,
} from "./createPageSplitterPipelineRequest.js";
/** PageSplitter: splits OCR'd documents by page number */
export interface CreatePipelineRequestV2PageSplitterVariant
  extends CreatePageSplitterPipelineRequest {
  type: "page_splitter";
}

/** Converts `CreatePipelineRequestV2PageSplitterVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2PageSplitterVariantSerializer = {
  parse(json: any): CreatePipelineRequestV2PageSplitterVariant {
    return {
      ...extraProperties(json, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreatePageSplitterPipelineRequestSerializer.parse(json), [
        "destination",
        "pipeline",
        "source",
      ]),
      type: json["type"] ?? "page_splitter",
    };
  },

  serialize(value: CreatePipelineRequestV2PageSplitterVariant): any {
    return {
      ...extraProperties(value, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreatePageSplitterPipelineRequestSerializer.serialize(value), [
        "destination",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "page_splitter",
    };
  },
};
