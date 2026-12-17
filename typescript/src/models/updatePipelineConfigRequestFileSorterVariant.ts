// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateFileSorterRequest,
  UpdateFileSorterRequestSerializer,
} from "./updateFileSorterRequest.js";

export interface UpdatePipelineConfigRequestFileSorterVariant
  extends UpdateFileSorterRequest {
  type: "file_sorter";
}

/** Converts `UpdatePipelineConfigRequestFileSorterVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestFileSorterVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestFileSorterVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "classification",
        "destination",
        "max_duration_minutes",
        "metadata_storage",
        "routing",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateFileSorterRequestSerializer.parse(json, path), [
        "classification",
        "destination",
        "maxDurationMinutes",
        "metadataStorage",
        "routing",
        "schedule",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "file_sorter")
          : "file_sorter",
    };
  },

  serialize(value: UpdatePipelineConfigRequestFileSorterVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "classification",
        "destination",
        "maxDurationMinutes",
        "metadataStorage",
        "routing",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateFileSorterRequestSerializer.serialize(value), [
        "classification",
        "destination",
        "max_duration_minutes",
        "metadata_storage",
        "routing",
        "schedule",
        "source",
      ]),
      type: value.type ?? "file_sorter",
    };
  },
};
