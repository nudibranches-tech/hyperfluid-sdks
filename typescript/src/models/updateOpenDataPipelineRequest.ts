// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import {
  type OpenDataSourceConfig,
  OpenDataSourceConfigSerializer,
} from "./openDataSourceConfig.js";
/** Edit an open data import of a catalog dataset. */
export interface UpdateOpenDataPipelineRequest {
  destination: MetadataStorageConfig;
  schedule?: string | null | undefined;
  source: OpenDataSourceConfig;
}

/** Converts `UpdateOpenDataPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateOpenDataPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateOpenDataPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destination", "schedule", "source"]),
      destination: MetadataStorageConfigSerializer.parse(
        json["destination"],
        decodePath(path, "destination")
      ),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      source: OpenDataSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateOpenDataPipelineRequest): any {
    return {
      ...extraProperties(value, ["destination", "schedule", "source"]),
      destination: MetadataStorageConfigSerializer.serialize(value.destination),
      schedule: value.schedule,
      source: OpenDataSourceConfigSerializer.serialize(value.source),
    };
  },
};
