// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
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
  parse(json: any): CreatePipelineRequestV2SharePointVariant {
    return {
      ...extraProperties(json, [
        "type",
        "bucket_name",
        "destination_prefix",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      ...pickProperties(CreateSharePointPipelineRequestSerializer.parse(json), [
        "bucketName",
        "destinationPrefix",
        "extraction",
        "harborId",
        "pipeline",
        "source",
      ]),
      type: json["type"] ?? "share_point",
    };
  },

  serialize(value: CreatePipelineRequestV2SharePointVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "bucketName",
        "destinationPrefix",
        "extraction",
        "harborId",
        "pipeline",
        "source",
      ]),
      ...pickProperties(CreateSharePointPipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "destination_prefix",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "share_point",
    };
  },
};
