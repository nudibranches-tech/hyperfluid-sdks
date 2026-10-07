// this file is @generated
import { extraProperties } from "../json.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/** PageSplitter pipeline request: splits OCR'd documents by page markers */
export interface CreatePageSplitterPipelineRequest {
  destination: MetadataStorageConfig;
  pipeline: PipelineMetadata;
  source: MetadataStorageConfig;
}

/** Converts `CreatePageSplitterPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePageSplitterPipelineRequestSerializer = {
  parse(json: any): CreatePageSplitterPipelineRequest {
    return {
      ...extraProperties(json, ["destination", "pipeline", "source"]),
      destination: MetadataStorageConfigSerializer.parse(json["destination"]),
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      source: MetadataStorageConfigSerializer.parse(json["source"]),
    };
  },

  serialize(value: CreatePageSplitterPipelineRequest): any {
    return {
      ...extraProperties(value, ["destination", "pipeline", "source"]),
      destination: MetadataStorageConfigSerializer.serialize(value.destination),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: MetadataStorageConfigSerializer.serialize(value.source),
    };
  },
};
