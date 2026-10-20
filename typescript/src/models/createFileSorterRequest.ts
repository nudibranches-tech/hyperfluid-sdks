// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type ClassificationConfig,
  ClassificationConfigSerializer,
} from "./classificationConfig.js";
import {
  type FileSorterDestinationConfig,
  FileSorterDestinationConfigSerializer,
} from "./fileSorterDestinationConfig.js";
import {
  type FileSorterRoutingConfig,
  FileSorterRoutingConfigSerializer,
} from "./fileSorterRoutingConfig.js";
import {
  type FileSorterSourceConfig,
  FileSorterSourceConfigSerializer,
} from "./fileSorterSourceConfig.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
/** FileSorter pipeline request with semantic groupings */
export interface CreateFileSorterRequest {
  classification: ClassificationConfig;
  destination: FileSorterDestinationConfig;
  metadataStorage: MetadataStorageConfig;
  pipeline: PipelineMetadata;
  routing: FileSorterRoutingConfig;
  source: FileSorterSourceConfig;
}

/** Converts `CreateFileSorterRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFileSorterRequestSerializer = {
  parse(json: any, path = "$"): CreateFileSorterRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "classification",
        "destination",
        "metadata_storage",
        "pipeline",
        "routing",
        "source",
      ]),
      classification: ClassificationConfigSerializer.parse(
        json["classification"],
        decodePath(path, "classification")
      ),
      destination: FileSorterDestinationConfigSerializer.parse(
        json["destination"],
        decodePath(path, "destination")
      ),
      metadataStorage: MetadataStorageConfigSerializer.parse(
        json["metadata_storage"],
        decodePath(path, "metadata_storage")
      ),
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      routing: FileSorterRoutingConfigSerializer.parse(
        json["routing"],
        decodePath(path, "routing")
      ),
      source: FileSorterSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: CreateFileSorterRequest): any {
    return {
      ...extraProperties(value, [
        "classification",
        "destination",
        "metadataStorage",
        "pipeline",
        "routing",
        "source",
      ]),
      classification: ClassificationConfigSerializer.serialize(value.classification),
      destination: FileSorterDestinationConfigSerializer.serialize(value.destination),
      metadata_storage: MetadataStorageConfigSerializer.serialize(value.metadataStorage),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      routing: FileSorterRoutingConfigSerializer.serialize(value.routing),
      source: FileSorterSourceConfigSerializer.serialize(value.source),
    };
  },
};
