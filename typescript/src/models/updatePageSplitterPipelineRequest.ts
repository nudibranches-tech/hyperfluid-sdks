// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
/** Edit a PageSplitter pipeline. */
export interface UpdatePageSplitterPipelineRequest {
  destination: MetadataStorageConfig;
  maxDurationMinutes?: number | null | undefined;
  schedule?: string | null | undefined;
  source: MetadataStorageConfig;
}

/** Converts `UpdatePageSplitterPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePageSplitterPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdatePageSplitterPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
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

  serialize(value: UpdatePageSplitterPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      destination: MetadataStorageConfigSerializer.serialize(value.destination),
      max_duration_minutes: value.maxDurationMinutes,
      schedule: value.schedule,
      source: MetadataStorageConfigSerializer.serialize(value.source),
    };
  },
};
