// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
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
/** Edit a FileSorter pipeline. */
export interface UpdateFileSorterRequest {
  classification: ClassificationConfig;
  destination: FileSorterDestinationConfig;
  maxDurationMinutes?: number | null | undefined;
  metadataStorage: MetadataStorageConfig;
  routing: FileSorterRoutingConfig;
  schedule?: string | null | undefined;
  source: FileSorterSourceConfig;
}

/** Converts `UpdateFileSorterRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateFileSorterRequestSerializer = {
  parse(json: any, path = "$"): UpdateFileSorterRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "classification",
        "destination",
        "max_duration_minutes",
        "metadata_storage",
        "routing",
        "schedule",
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
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      metadataStorage: MetadataStorageConfigSerializer.parse(
        json["metadata_storage"],
        decodePath(path, "metadata_storage")
      ),
      routing: FileSorterRoutingConfigSerializer.parse(
        json["routing"],
        decodePath(path, "routing")
      ),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      source: FileSorterSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateFileSorterRequest): any {
    return {
      ...extraProperties(value, [
        "classification",
        "destination",
        "maxDurationMinutes",
        "metadataStorage",
        "routing",
        "schedule",
        "source",
      ]),
      classification: ClassificationConfigSerializer.serialize(value.classification),
      destination: FileSorterDestinationConfigSerializer.serialize(value.destination),
      max_duration_minutes: value.maxDurationMinutes,
      metadata_storage: MetadataStorageConfigSerializer.serialize(value.metadataStorage),
      routing: FileSorterRoutingConfigSerializer.serialize(value.routing),
      schedule: value.schedule,
      source: FileSorterSourceConfigSerializer.serialize(value.source),
    };
  },
};
