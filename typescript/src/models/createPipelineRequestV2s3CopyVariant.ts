// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateS3CopyPipelineRequest,
  CreateS3CopyPipelineRequestSerializer,
} from "./createS3CopyPipelineRequest.js";
/** S3Copy: S3 source → S3 destination */
export interface CreatePipelineRequestV2s3CopyVariant
  extends CreateS3CopyPipelineRequest {
  type: "s3_copy";
}

/** Converts `CreatePipelineRequestV2s3CopyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2s3CopyVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2s3CopyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreateS3CopyPipelineRequestSerializer.parse(json, path), [
        "destination",
        "pipeline",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_copy")
          : "s3_copy",
    };
  },

  serialize(value: CreatePipelineRequestV2s3CopyVariant): any {
    return {
      ...extraProperties(value, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreateS3CopyPipelineRequestSerializer.serialize(value), [
        "destination",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "s3_copy",
    };
  },
};
