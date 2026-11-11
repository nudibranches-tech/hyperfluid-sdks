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
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
import {
  type SystemOneQuestion,
  SystemOneQuestionSerializer,
} from "./systemOneQuestion.js";
/**
 * A `DecisionScan` pipeline: one self-contained columns-mode decide step over
 * an Iceberg table, writing column labels and raising the table's sensitivity.
 */
export interface CreateDecisionScanPipelineRequest {
  pipeline: PipelineMetadata;
  /** System One questions keyed by question id `[a-z0-9_]{1,32}`. */
  questions: { [key: string]: SystemOneQuestion };
  /** Sampled values per column (absent means 20, at most 200). */
  sampleRows?: number | null | undefined;
  sensitivity?: DecideSensitivity | null | undefined;
  source: MetadataStorageConfig;
  /** Per-model gateway URL, as in [`DecideStepConfig::url`]. */
  url: string;
}

/** Converts `CreateDecisionScanPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDecisionScanPipelineRequestSerializer = {
  parse(json: any, path = "$"): CreateDecisionScanPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "pipeline",
        "questions",
        "sample_rows",
        "sensitivity",
        "source",
        "url",
      ]),
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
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

  serialize(value: CreateDecisionScanPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "pipeline",
        "questions",
        "sampleRows",
        "sensitivity",
        "source",
        "url",
      ]),
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      questions: Object.fromEntries(
        Object.entries(value.questions).map(([key, entry]) => [
          key,
          SystemOneQuestionSerializer.serialize(entry),
        ])
      ),
      sample_rows: value.sampleRows,
      sensitivity:
        value.sensitivity != null
          ? DecideSensitivitySerializer.serialize(value.sensitivity)
          : value.sensitivity,
      source: MetadataStorageConfigSerializer.serialize(value.source),
      url: value.url,
    };
  },
};
