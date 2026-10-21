// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): CreateS3CopyPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destination", "pipeline", "source"]),
      destination: CopyDestinationConfigSerializer.parse(
        json["destination"],
        decodePath(path, "destination")
      ),
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      source: CopyS3SourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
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
