// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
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
  parse(json: any): UpdatePipelineConfigRequestGDriveVariant {
    return {
      ...extraProperties(json, [
        "type",
        "bucket_name",
        "destination_prefix",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateGDrivePipelineRequestSerializer.parse(json), [
        "bucketName",
        "destinationPrefix",
        "schedule",
        "source",
      ]),
      type: json["type"] ?? "g_drive",
    };
  },

  serialize(value: UpdatePipelineConfigRequestGDriveVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "bucketName",
        "destinationPrefix",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateGDrivePipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "destination_prefix",
        "schedule",
        "source",
      ]),
      type: value.type ?? "g_drive",
    };
  },
};
