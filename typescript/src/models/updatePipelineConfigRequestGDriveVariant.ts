// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateGDrivePipelineRequest,
  UpdateGDrivePipelineRequestSerializer,
} from "./updateGDrivePipelineRequest.js";
/**
 * GDrive: update the service account, shared drive, folder or
 * destination of an existing connector.
 */
export interface UpdatePipelineConfigRequestGDriveVariant
  extends UpdateGDrivePipelineRequest {
  type: "g_drive";
}

/** Converts `UpdatePipelineConfigRequestGDriveVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestGDriveVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestGDriveVariant {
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
      ...pickProperties(UpdateGDrivePipelineRequestSerializer.parse(json, path), [
        "bucketName",
        "destinationPrefix",
        "externalDestination",
        "schedule",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "g_drive")
          : "g_drive",
    };
  },

  serialize(value: UpdatePipelineConfigRequestGDriveVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "bucketName",
        "destinationPrefix",
        "externalDestination",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateGDrivePipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "destination_prefix",
        "external_destination",
        "schedule",
        "source",
      ]),
      type: value.type ?? "g_drive",
    };
  },
};
