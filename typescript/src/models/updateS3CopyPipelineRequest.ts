// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CopyDestinationConfig,
  CopyDestinationConfigSerializer,
} from "./copyDestinationConfig.js";
import {
  type CopyS3SourceConfig,
  CopyS3SourceConfigSerializer,
} from "./copyS3SourceConfig.js";
/** Edit an S3-to-S3 copy pipeline. */
export interface UpdateS3CopyPipelineRequest {
  destination: CopyDestinationConfig;
  maxDurationMinutes?: number | null | undefined;
  schedule?: string | null | undefined;
  source: CopyS3SourceConfig;
}

/** Converts `UpdateS3CopyPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateS3CopyPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateS3CopyPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      destination: CopyDestinationConfigSerializer.parse(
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
      source: CopyS3SourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateS3CopyPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      destination: CopyDestinationConfigSerializer.serialize(value.destination),
      max_duration_minutes: value.maxDurationMinutes,
      schedule: value.schedule,
      source: CopyS3SourceConfigSerializer.serialize(value.source),
    };
  },
};
