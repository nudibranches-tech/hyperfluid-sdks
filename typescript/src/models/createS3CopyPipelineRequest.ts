// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CopyDestinationConfig,
  CopyDestinationConfigSerializer,
} from "./copyDestinationConfig.js";
import {
  type CopyS3SourceConfig,
  CopyS3SourceConfigSerializer,
} from "./copyS3SourceConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/** S3-to-S3 copy pipeline request */
export interface CreateS3CopyPipelineRequest {
  destination: CopyDestinationConfig;
  pipeline: PipelineMetadata;
  source: CopyS3SourceConfig;
}

/** Converts `CreateS3CopyPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateS3CopyPipelineRequestSerializer = {
  parse(json: any): CreateS3CopyPipelineRequest {
    return {
      ...extraProperties(json, ["destination", "pipeline", "source"]),
      destination: CopyDestinationConfigSerializer.parse(json["destination"]),
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      source: CopyS3SourceConfigSerializer.parse(json["source"]),
    };
  },

  serialize(value: CreateS3CopyPipelineRequest): any {
    return {
      ...extraProperties(value, ["destination", "pipeline", "source"]),
      destination: CopyDestinationConfigSerializer.serialize(value.destination),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: CopyS3SourceConfigSerializer.serialize(value.source),
    };
  },
};
