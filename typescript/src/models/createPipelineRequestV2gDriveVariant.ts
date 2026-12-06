// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateGDrivePipelineRequest,
  CreateGDrivePipelineRequestSerializer,
} from "./createGDrivePipelineRequest.js";
/** GDrive: download files from GDrive and load into S3 */
export interface CreatePipelineRequestV2gDriveVariant
  extends CreateGDrivePipelineRequest {
  type: "g_drive";
}

/** Converts `CreatePipelineRequestV2gDriveVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2gDriveVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2gDriveVariant {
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
      ...pickProperties(CreateGDrivePipelineRequestSerializer.parse(json, path), [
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
          ? (decodeString(json["type"], path, "type") as "g_drive")
          : "g_drive",
    };
  },

  serialize(value: CreatePipelineRequestV2gDriveVariant): any {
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
      ...pickProperties(CreateGDrivePipelineRequestSerializer.serialize(value), [
        "bucket_name",
        "decision",
        "destination_prefix",
        "external_destination",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "g_drive",
    };
  },
};
