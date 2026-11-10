// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DecideStepConfig, DecideStepConfigSerializer } from "./decideStepConfig.js";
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
  decision?: DecideStepConfig | null | undefined;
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
  parse(json: any, path = "$"): CreateGDrivePipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "decision",
        "destination_prefix",
        "extraction",
        "harbor_id",
        "pipeline",
        "source",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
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
      source: GDriveSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: CreateGDrivePipelineRequest): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "decision",
        "destinationPrefix",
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
