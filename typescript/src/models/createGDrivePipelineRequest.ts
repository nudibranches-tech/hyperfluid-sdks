// this file is @generated
import { extraProperties } from "../json.js";
import {
  type GDriveExtractionConfig,
  GDriveExtractionConfigSerializer,
} from "./gDriveExtractionConfig.js";
import {
  type GDriveSourceConfig,
  GDriveSourceConfigSerializer,
} from "./gDriveSourceConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";

export interface CreateGDrivePipelineRequest {
  /** HFBucket CRD name (must be Ready) */
  bucketName: string;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  extraction?: GDriveExtractionConfig | null | undefined;
  /** Harbor UUID that owns the destination bucket */
  harborId: string;
  pipeline: PipelineMetadata;
  source: GDriveSourceConfig;
}

/** Converts `CreateGDrivePipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGDrivePipelineRequestSerializer = {
  parse(json: any): CreateGDrivePipelineRequest {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "destination_prefix",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      bucketName: json["bucket_name"],
      destinationPrefix: json["destination_prefix"],
      extraction:
        json["extraction"] != null
          ? GDriveExtractionConfigSerializer.parse(json["extraction"])
          : json["extraction"],
      harborId: json["harbor_id"],
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      source: GDriveSourceConfigSerializer.parse(json["source"]),
    };
  },

  serialize(value: CreateGDrivePipelineRequest): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "destinationPrefix",
        "extraction",
        "harborId",
        "pipeline",
        "source",
      ]),
      bucket_name: value.bucketName,
      destination_prefix: value.destinationPrefix,
      extraction:
        value.extraction != null
          ? GDriveExtractionConfigSerializer.serialize(value.extraction)
          : value.extraction,
      harbor_id: value.harborId,
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: GDriveSourceConfigSerializer.serialize(value.source),
    };
  },
};
