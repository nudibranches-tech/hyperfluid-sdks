// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdatePageSplitterPipelineRequest,
  UpdatePageSplitterPipelineRequestSerializer,
} from "./updatePageSplitterPipelineRequest.js";

export interface UpdatePipelineConfigRequestPageSplitterVariant
  extends UpdatePageSplitterPipelineRequest {
  type: "page_splitter";
}

/** Converts `UpdatePipelineConfigRequestPageSplitterVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestPageSplitterVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestPageSplitterVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdatePageSplitterPipelineRequestSerializer.parse(json, path), [
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "page_splitter")
          : "page_splitter",
    };
  },

  serialize(value: UpdatePipelineConfigRequestPageSplitterVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdatePageSplitterPipelineRequestSerializer.serialize(value), [
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      type: value.type ?? "page_splitter",
    };
  },
};
