// this file is @generated
import { extraProperties } from "../json.js";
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
  /** HFBucket CRD name (must be Ready), within the pipeline's existing Harbor */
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
  parse(json: any): UpdateGDrivePipelineRequest {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "destination_prefix",
        "schedule",
        "source",
      ]),
      bucketName: json["bucket_name"],
      destinationPrefix: json["destination_prefix"],
      schedule: json["schedule"],
      source: UpdateGDriveSourceConfigSerializer.parse(json["source"]),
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
