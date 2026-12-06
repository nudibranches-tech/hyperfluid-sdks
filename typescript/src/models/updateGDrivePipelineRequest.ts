// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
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
   * Exactly one of `bucket_name` and `external_destination` is required.
   */
  bucketName?: string | null | undefined;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  externalDestination?: ExternalS3Bucket | null | undefined;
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
        "external_destination",
        "schedule",
        "source",
      ]),
      bucketName:
        json["bucket_name"] != null
          ? decodeString(json["bucket_name"], path, "bucket_name")
          : json["bucket_name"],
      destinationPrefix:
        json["destination_prefix"] != null
          ? decodeString(json["destination_prefix"], path, "destination_prefix")
          : json["destination_prefix"],
      externalDestination:
        json["external_destination"] != null
          ? ExternalS3BucketSerializer.parse(
              json["external_destination"],
              decodePath(path, "external_destination")
            )
          : json["external_destination"],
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
        "externalDestination",
        "schedule",
        "source",
      ]),
      bucket_name: value.bucketName,
      destination_prefix: value.destinationPrefix,
      external_destination:
        value.externalDestination != null
          ? ExternalS3BucketSerializer.serialize(value.externalDestination)
          : value.externalDestination,
      schedule: value.schedule,
      source: UpdateGDriveSourceConfigSerializer.serialize(value.source),
    };
  },
};
