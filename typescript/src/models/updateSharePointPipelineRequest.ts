// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
import {
  type UpdateSharePointSourceConfig,
  UpdateSharePointSourceConfigSerializer,
} from "./updateSharePointSourceConfig.js";
/** Update a SharePoint connector's settings without recreating the pipeline. */
export interface UpdateSharePointPipelineRequest {
  /**
   * Name of the destination bucket (must be Ready). The destination is resolved in the
   * harbor that owns the bucket, which may differ from the pipeline's.
   * Exactly one of `bucket_name` and `external_destination` is required.
   */
  bucketName?: string | null | undefined;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  externalDestination?: ExternalS3Bucket | null | undefined;
  /**
   * New cron expression or `"one_off"`. Omit to leave the schedule
   * unchanged. Must keep the pipeline's existing run cadence *kind* - a
   * one-off connector cannot become recurring through this endpoint, and
   * vice versa, because that also means swapping the underlying
   * Kubernetes `Job` for a `CronJob` (or back), which the platform does
   * not do to a live pipeline. Delete and recreate the connector to change
   * that.
   */
  schedule?: string | null | undefined;
  source: UpdateSharePointSourceConfig;
}

/** Converts `UpdateSharePointPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSharePointPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateSharePointPipelineRequest {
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
      source: UpdateSharePointSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateSharePointPipelineRequest): any {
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
      source: UpdateSharePointSourceConfigSerializer.serialize(value.source),
    };
  },
};
