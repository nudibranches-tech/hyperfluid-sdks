// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
import {
  type UpdateSharePointSourceConfig,
  UpdateSharePointSourceConfigSerializer,
} from "./updateSharePointSourceConfig.js";
/**
 * Update a SharePoint connector's settings without recreating the pipeline.
 *
 * Every field here states the value the connector should end up with, the
 * same "not a patch" contract [`UpdatePipelineRequest`] already uses for
 * `suspend`/`max_duration_minutes` - except the credential pair, which is the
 * one field the console can never echo back into a form (it is never
 * resolved server-side, let alone sent to the browser). Leaving both
 * `client_secret` and `client_secret_secret` unset means "keep the credential
 * this connector already has"; naming exactly one replaces it, the same
 * choice [`api_key::exactly_one_key`] enforces at creation.
 *
 * `pipeline.name`/`id`, `harbor_id` and text extraction are deliberately
 * absent: a pipeline's name is its identity and never changes, and moving a
 * connector to a different Harbor means moving its CRD to a different
 * namespace, which is not a field update. Extraction is a structural change
 * (new steps, new Trino connections), not a value swap, so it stays
 * read-only from this endpoint too.
 */
export interface UpdateSharePointPipelineRequest {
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
   * unchanged. Must keep the pipeline's existing run cadence *kind* - a
   * one-off connector cannot become recurring through this endpoint, and
   * vice versa, because that also means swapping the underlying
   * Kubernetes `Job` for a `CronJob` (or back), which the operator does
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
