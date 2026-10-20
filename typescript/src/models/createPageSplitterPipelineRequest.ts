// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): CreatePageSplitterPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destination", "pipeline", "source"]),
      destination: MetadataStorageConfigSerializer.parse(
        json["destination"],
        decodePath(path, "destination")
      ),
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      source: MetadataStorageConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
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
