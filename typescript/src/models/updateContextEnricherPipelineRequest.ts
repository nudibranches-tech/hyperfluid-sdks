// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ClassificationConfig,
  ClassificationConfigSerializer,
} from "./classificationConfig.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
/** Edit a ContextEnricher pipeline. */
export interface UpdateContextEnricherPipelineRequest {
  classification: ClassificationConfig;
  destination: MetadataStorageConfig;
  maxDurationMinutes?: number | null | undefined;
  schedule?: string | null | undefined;
  source: MetadataStorageConfig;
}

/** Converts `UpdateContextEnricherPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateContextEnricherPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateContextEnricherPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "classification",
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      classification: ClassificationConfigSerializer.parse(
        json["classification"],
        decodePath(path, "classification")
      ),
      destination: MetadataStorageConfigSerializer.parse(
        json["destination"],
        decodePath(path, "destination")
      ),
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      source: MetadataStorageConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateContextEnricherPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "classification",
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      classification: ClassificationConfigSerializer.serialize(value.classification),
      destination: MetadataStorageConfigSerializer.serialize(value.destination),
      max_duration_minutes: value.maxDurationMinutes,
      schedule: value.schedule,
      source: MetadataStorageConfigSerializer.serialize(value.source),
    };
  },
};
