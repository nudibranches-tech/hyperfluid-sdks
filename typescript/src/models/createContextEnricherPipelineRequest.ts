// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ClassificationConfig,
  ClassificationConfigSerializer,
} from "./classificationConfig.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/**
 * Context Enricher pipeline request: enrich Iceberg table with L0/L1 abstracts via LLM.
 * Reads content (L2) from a source table, writes enriched rows (content + L0 + L1) to a destination table.
 * Enables lineage: object storage → OCR → ice_raw → hippocampe → ice_enriched
 */
export interface CreateContextEnricherPipelineRequest {
  classification: ClassificationConfig;
  destination: MetadataStorageConfig;
  pipeline: PipelineMetadata;
  source: MetadataStorageConfig;
}

/** Converts `CreateContextEnricherPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateContextEnricherPipelineRequestSerializer = {
  parse(json: any): CreateContextEnricherPipelineRequest {
    return {
      ...extraProperties(json, ["classification", "destination", "pipeline", "source"]),
      classification: ClassificationConfigSerializer.parse(json["classification"]),
      destination: MetadataStorageConfigSerializer.parse(json["destination"]),
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      source: MetadataStorageConfigSerializer.parse(json["source"]),
    };
  },

  serialize(value: CreateContextEnricherPipelineRequest): any {
    return {
      ...extraProperties(value, ["classification", "destination", "pipeline", "source"]),
      classification: ClassificationConfigSerializer.serialize(value.classification),
      destination: MetadataStorageConfigSerializer.serialize(value.destination),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      source: MetadataStorageConfigSerializer.serialize(value.source),
    };
  },
};
