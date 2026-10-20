// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type CopyDestinationConfig,
  CopyDestinationConfigSerializer,
} from "./copyDestinationConfig.js";
import { type CopySourceConfig, CopySourceConfigSerializer } from "./copySourceConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/** Copy pipeline request: Import API source → S3 destination */
export interface CreateCopyPipelineRequest {
  destination: CopyDestinationConfig;
  pipeline: PipelineMetadata;
  source: CopySourceConfig;
}

/** Converts `CreateCopyPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateCopyPipelineRequestSerializer = {
  parse(json: any, path = "$"): CreateCopyPipelineRequest {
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
      source: CopySourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: CreateCopyPipelineRequest): any {
    return {
      ...extraProperties(value, ["destination", "pipeline", "source"]),
      destination: CopyDestinationConfigSerializer.serialize(value.destination),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: CopySourceConfigSerializer.serialize(value.source),
    };
  },
};
