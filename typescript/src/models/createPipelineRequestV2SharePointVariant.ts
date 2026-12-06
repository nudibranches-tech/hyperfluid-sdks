// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateSharePointPipelineRequest,
  CreateSharePointPipelineRequestSerializer,
} from "./createSharePointPipelineRequest.js";
/** SharePoint: download files from a SharePoint document library into S3 */
export interface CreatePipelineRequestV2SharePointVariant
  extends CreateSharePointPipelineRequest {
  type: "share_point";
}

/** Converts `CreatePipelineRequestV2SharePointVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2SharePointVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2SharePointVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "bucket_name",
        "decision",
        "destination_prefix",
        "external_destination",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      ...pickProperties(CreateSharePointPipelineRequestSerializer.parse(json, path), [
        "bucketName",
        "decision",
        "destinationPrefix",
        "externalDestination",
        "extraction",
        "harborId",
        "pipeline",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "share_point")
          : "share_point",
    };
  },

  serialize(value: CreatePipelineRequestV2SharePointVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "bucketName",
        "decision",
        "destinationPrefix",
        "externalDestination",
        "extraction",
        "harborId",
        "pipeline",
        "source",
      ]),
      ...pickProperties(CreateSharePointPipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "decision",
        "destination_prefix",
        "external_destination",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "share_point",
    };
  },
};
