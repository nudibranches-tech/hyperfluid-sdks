// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateS3CopyPipelineRequest,
  UpdateS3CopyPipelineRequestSerializer,
} from "./updateS3CopyPipelineRequest.js";

export interface UpdatePipelineConfigRequestS3CopyVariant
  extends UpdateS3CopyPipelineRequest {
  type: "s3_copy";
}

/** Converts `UpdatePipelineConfigRequestS3CopyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestS3CopyVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestS3CopyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateS3CopyPipelineRequestSerializer.parse(json, path), [
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_copy")
          : "s3_copy",
    };
  },

  serialize(value: UpdatePipelineConfigRequestS3CopyVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateS3CopyPipelineRequestSerializer.serialize(value), [
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      type: value.type ?? "s3_copy",
    };
  },
};
