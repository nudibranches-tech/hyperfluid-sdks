// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import {
  type UpdateSharePointPipelineRequest,
  UpdateSharePointPipelineRequestSerializer,
} from "./updateSharePointPipelineRequest.js";
/**
 * SharePoint: update the site, library, folder, Entra ID credential or
 * destination of an existing connector.
 */
export interface UpdatePipelineConfigRequestSharePointVariant
  extends UpdateSharePointPipelineRequest {
  type: "share_point";
}

/** Converts `UpdatePipelineConfigRequestSharePointVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestSharePointVariantSerializer = {
  parse(json: any): UpdatePipelineConfigRequestSharePointVariant {
    return {
      ...extraProperties(json, [
        "type",
        "bucket_name",
        "destination_prefix",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateSharePointPipelineRequestSerializer.parse(json), [
        "bucketName",
        "destinationPrefix",
        "schedule",
        "source",
      ]),
      type: json["type"] ?? "share_point",
    };
  },

  serialize(value: UpdatePipelineConfigRequestSharePointVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "bucketName",
        "destinationPrefix",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateSharePointPipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "destination_prefix",
        "schedule",
        "source",
      ]),
      type: value.type ?? "share_point",
    };
  },
};
