// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): UpdatePipelineConfigRequestSharePointVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "bucket_name",
        "destination_prefix",
        "external_destination",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateSharePointPipelineRequestSerializer.parse(json, path), [
        "bucketName",
        "destinationPrefix",
        "externalDestination",
        "schedule",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "share_point")
          : "share_point",
    };
  },

  serialize(value: UpdatePipelineConfigRequestSharePointVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "bucketName",
        "destinationPrefix",
        "externalDestination",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateSharePointPipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "destination_prefix",
        "external_destination",
        "schedule",
        "source",
      ]),
      type: value.type ?? "share_point",
    };
  },
};
