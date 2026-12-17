// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateOpenDataPipelineRequest,
  UpdateOpenDataPipelineRequestSerializer,
} from "./updateOpenDataPipelineRequest.js";
/** An open data import of a catalog dataset. */
export interface UpdatePipelineConfigRequestOpenDataVariant
  extends UpdateOpenDataPipelineRequest {
  type: "open_data";
}

/** Converts `UpdatePipelineConfigRequestOpenDataVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestOpenDataVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestOpenDataVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "destination", "schedule", "source"]),
      ...pickProperties(UpdateOpenDataPipelineRequestSerializer.parse(json, path), [
        "destination",
        "schedule",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "open_data")
          : "open_data",
    };
  },

  serialize(value: UpdatePipelineConfigRequestOpenDataVariant): any {
    return {
      ...extraProperties(value, ["type", "destination", "schedule", "source"]),
      ...pickProperties(UpdateOpenDataPipelineRequestSerializer.serialize(value), [
        "destination",
        "schedule",
        "source",
      ]),
      type: value.type ?? "open_data",
    };
  },
};
