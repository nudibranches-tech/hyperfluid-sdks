// this file is @generated
import { extraProperties } from "../json.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import {
  type OpenDataSourceConfig,
  OpenDataSourceConfigSerializer,
} from "./openDataSourceConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/** Open Data pipeline request: download open data CSV and load into Iceberg table */
export interface CreateOpenDataPipelineRequest {
  destination: MetadataStorageConfig;
  pipeline: PipelineMetadata;
  source: OpenDataSourceConfig;
}

/** Converts `CreateOpenDataPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateOpenDataPipelineRequestSerializer = {
  parse(json: any): CreateOpenDataPipelineRequest {
    return {
      ...extraProperties(json, ["destination", "pipeline", "source"]),
      destination: MetadataStorageConfigSerializer.parse(json["destination"]),
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      source: OpenDataSourceConfigSerializer.parse(json["source"]),
    };
  },

  serialize(value: CreateOpenDataPipelineRequest): any {
    return {
      ...extraProperties(value, ["destination", "pipeline", "source"]),
      destination: MetadataStorageConfigSerializer.serialize(value.destination),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: OpenDataSourceConfigSerializer.serialize(value.source),
    };
  },
};
