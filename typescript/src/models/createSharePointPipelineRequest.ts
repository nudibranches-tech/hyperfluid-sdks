// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DecideStepConfig, DecideStepConfigSerializer } from "./decideStepConfig.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
import {
  type GDriveExtractionConfig,
  GDriveExtractionConfigSerializer,
} from "./gDriveExtractionConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
import {
  type SharePointSourceConfig,
  SharePointSourceConfigSerializer,
} from "./sharePointSourceConfig.js";
/**
 * Create a SharePoint connector: copy files from a SharePoint document library
 * into an S3 bucket, optionally extracting their text into an Iceberg table.
 *
 * The extraction block is [`GDriveExtractionConfig`], reused rather than
 * copied. Nothing in it is specific to Google Drive — it is "the extraction
 * step a file connector appends", with the same two variants and the same OCR
 * configuration — and the name lags for the reason [`api_key::ApiKey`]'s does:
 * renaming it would churn the OpenAPI schema, the generated console client and
 * the CLI's progenitor types for no behavioural gain.
 */
export interface CreateSharePointPipelineRequest {
  /**
   * HFBucket CRD name (must be Ready). Exactly one of `bucket_name` and
   * `external_destination` is required.
   */
  bucketName?: string | null | undefined;
  decision?: DecideStepConfig | null | undefined;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  externalDestination?: ExternalS3Bucket | null | undefined;
  extraction?: GDriveExtractionConfig | null | undefined;
  /** Harbor UUID that owns the destination bucket */
  harborId: string;
  pipeline: PipelineMetadata;
  source: SharePointSourceConfig;
}

/** Converts `CreateSharePointPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSharePointPipelineRequestSerializer = {
  parse(json: any, path = "$"): CreateSharePointPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "decision",
        "destination_prefix",
        "external_destination",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      bucketName:
        json["bucket_name"] != null
          ? decodeString(json["bucket_name"], path, "bucket_name")
          : json["bucket_name"],
      decision:
        json["decision"] != null
          ? DecideStepConfigSerializer.parse(
              json["decision"],
              decodePath(path, "decision")
            )
          : json["decision"],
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
      extraction:
        json["extraction"] != null
          ? GDriveExtractionConfigSerializer.parse(
              json["extraction"],
              decodePath(path, "extraction")
            )
          : json["extraction"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      source: SharePointSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: CreateSharePointPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "decision",
        "destinationPrefix",
        "externalDestination",
        "extraction",
        "harborId",
        "pipeline",
        "source",
      ]),
      bucket_name: value.bucketName,
      decision:
        value.decision != null
          ? DecideStepConfigSerializer.serialize(value.decision)
          : value.decision,
      destination_prefix: value.destinationPrefix,
      external_destination:
        value.externalDestination != null
          ? ExternalS3BucketSerializer.serialize(value.externalDestination)
          : value.externalDestination,
      extraction:
        value.extraction != null
          ? GDriveExtractionConfigSerializer.serialize(value.extraction)
          : value.extraction,
      harbor_id: value.harborId,
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: SharePointSourceConfigSerializer.serialize(value.source),
    };
  },
};
