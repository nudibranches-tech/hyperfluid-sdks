// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateCopyPipelineRequest,
  CreateCopyPipelineRequestSerializer,
} from "./createCopyPipelineRequest.js";
/** Copy: Import API source → S3 destination */
export interface CreatePipelineRequestV2CopyVariant extends CreateCopyPipelineRequest {
  type: "copy";
}

/** Converts `CreatePipelineRequestV2CopyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2CopyVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2CopyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreateCopyPipelineRequestSerializer.parse(json, path), [
        "destination",
        "pipeline",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "copy")
          : "copy",
    };
  },

  serialize(value: CreatePipelineRequestV2CopyVariant): any {
    return {
      ...extraProperties(value, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreateCopyPipelineRequestSerializer.serialize(value), [
        "destination",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "copy",
    };
  },
};
