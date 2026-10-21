// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type UpdateGDriveSourceConfig,
  UpdateGDriveSourceConfigSerializer,
} from "./updateGDriveSourceConfig.js";
/**
 * Update a GDrive connector's settings. Same contract as
 * [`UpdateSharePointPipelineRequest`] - see it for what is and is not
 * editable and why; the two connectors share one pipeline shape
 * ([`Self`]'s sibling `create_gdrive_pipeline_crd`/`create_sharepoint_pipeline_crd`
 * are deliberately identical, differing only in `source`).
 */
export interface UpdateGDrivePipelineRequest {
  /**
   * HFBucket CRD name (must be Ready). The destination is resolved in the
   * harbor that owns the bucket, which may differ from the pipeline's.
   */
  bucketName: string;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  /**
   * New cron expression or `"one_off"`. Omit to leave the schedule
   * unchanged; see [`UpdateSharePointPipelineRequest::schedule`] for why a
   * one-off/recurring switch is refused.
   */
  schedule?: string | null | undefined;
  source: UpdateGDriveSourceConfig;
}

/** Converts `UpdateGDrivePipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateGDrivePipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateGDrivePipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "destination_prefix",
        "schedule",
        "source",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      destinationPrefix:
        json["destination_prefix"] != null
          ? decodeString(json["destination_prefix"], path, "destination_prefix")
          : json["destination_prefix"],
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      source: UpdateGDriveSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateGDrivePipelineRequest): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "destinationPrefix",
        "schedule",
        "source",
      ]),
      bucket_name: value.bucketName,
      destination_prefix: value.destinationPrefix,
      schedule: value.schedule,
      source: UpdateGDriveSourceConfigSerializer.serialize(value.source),
    };
  },
};
