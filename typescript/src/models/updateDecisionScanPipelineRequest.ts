// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DecideSensitivity,
  DecideSensitivitySerializer,
} from "./decideSensitivity.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import {
  type SystemOneQuestion,
  SystemOneQuestionSerializer,
} from "./systemOneQuestion.js";
/** Edit a DecisionScan pipeline. */
export interface UpdateDecisionScanPipelineRequest {
  maxDurationMinutes?: number | null | undefined;
  questions: { [key: string]: SystemOneQuestion };
  sampleRows?: number | null | undefined;
  schedule?: string | null | undefined;
  sensitivity?: DecideSensitivity | null | undefined;
  source: MetadataStorageConfig;
  url: string;
}

/** Converts `UpdateDecisionScanPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDecisionScanPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateDecisionScanPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "max_duration_minutes",
        "questions",
        "sample_rows",
        "schedule",
        "sensitivity",
        "source",
        "url",
      ]),
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      questions: decodeMap(
        json["questions"],
        path,
        "questions",
        (entry: any, p: string, key: string) =>
          SystemOneQuestionSerializer.parse(entry, decodePath(p, key))
      ),
      sampleRows:
        json["sample_rows"] != null
          ? decodeInteger(json["sample_rows"], path, "sample_rows")
          : json["sample_rows"],
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      sensitivity:
        json["sensitivity"] != null
          ? DecideSensitivitySerializer.parse(
              json["sensitivity"],
              decodePath(path, "sensitivity")
            )
          : json["sensitivity"],
      source: MetadataStorageConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: UpdateDecisionScanPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "maxDurationMinutes",
        "questions",
        "sampleRows",
        "schedule",
        "sensitivity",
        "source",
        "url",
      ]),
      max_duration_minutes: value.maxDurationMinutes,
      questions: Object.fromEntries(
        Object.entries(value.questions).map(([key, entry]) => [
          key,
          SystemOneQuestionSerializer.serialize(entry),
        ])
      ),
      sample_rows: value.sampleRows,
      schedule: value.schedule,
      sensitivity:
        value.sensitivity != null
          ? DecideSensitivitySerializer.serialize(value.sensitivity)
          : value.sensitivity,
      source: MetadataStorageConfigSerializer.serialize(value.source),
      url: value.url,
    };
  },
};
