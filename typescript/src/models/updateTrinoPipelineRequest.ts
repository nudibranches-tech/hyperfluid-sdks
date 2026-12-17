// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ClassificationConfig,
  ClassificationConfigSerializer,
} from "./classificationConfig.js";
import { type DecideStepConfig, DecideStepConfigSerializer } from "./decideStepConfig.js";
import {
  type FileSorterSourceConfig,
  FileSorterSourceConfigSerializer,
} from "./fileSorterSourceConfig.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import {
  type OcrProviderConfig,
  OcrProviderConfigSerializer,
} from "./ocrProviderConfig.js";
import { type PipelineType, PipelineTypeSerializer } from "./pipelineType.js";
/** Edit a Trino pipeline (Markitdown, HephaistosPdfeed, Labelizer, Omnifeed). */
export interface UpdateTrinoPipelineRequest {
  classification?: ClassificationConfig | null | undefined;
  decision?: DecideStepConfig | null | undefined;
  /** Run budget in minutes; absent means "derive it from the schedule". */
  maxDurationMinutes?: number | null | undefined;
  metadataStorage: MetadataStorageConfig;
  ocrProvider?: OcrProviderConfig | null | undefined;
  pipelineType: PipelineType;
  /** New cron expression or `"one_off"`; omit to keep the schedule. */
  schedule?: string | null | undefined;
  source: FileSorterSourceConfig;
  splitByPage?: boolean | undefined;
}

/** Converts `UpdateTrinoPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateTrinoPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateTrinoPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "classification",
        "decision",
        "max_duration_minutes",
        "metadata_storage",
        "ocr_provider",
        "pipeline_type",
        "schedule",
        "source",
        "split_by_page",
      ]),
      classification:
        json["classification"] != null
          ? ClassificationConfigSerializer.parse(
              json["classification"],
              decodePath(path, "classification")
            )
          : json["classification"],
      decision:
        json["decision"] != null
          ? DecideStepConfigSerializer.parse(
              json["decision"],
              decodePath(path, "decision")
            )
          : json["decision"],
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      metadataStorage: MetadataStorageConfigSerializer.parse(
        json["metadata_storage"],
        decodePath(path, "metadata_storage")
      ),
      ocrProvider:
        json["ocr_provider"] != null
          ? OcrProviderConfigSerializer.parse(
              json["ocr_provider"],
              decodePath(path, "ocr_provider")
            )
          : json["ocr_provider"],
      pipelineType: PipelineTypeSerializer.parse(
        json["pipeline_type"],
        decodePath(path, "pipeline_type")
      ),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      source: FileSorterSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      splitByPage:
        json["split_by_page"] != null
          ? decodeBoolean(json["split_by_page"], path, "split_by_page")
          : undefined,
    };
  },

  serialize(value: UpdateTrinoPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "classification",
        "decision",
        "maxDurationMinutes",
        "metadataStorage",
        "ocrProvider",
        "pipelineType",
        "schedule",
        "source",
        "splitByPage",
      ]),
      classification:
        value.classification != null
          ? ClassificationConfigSerializer.serialize(value.classification)
          : value.classification,
      decision:
        value.decision != null
          ? DecideStepConfigSerializer.serialize(value.decision)
          : value.decision,
      max_duration_minutes: value.maxDurationMinutes,
      metadata_storage: MetadataStorageConfigSerializer.serialize(value.metadataStorage),
      ocr_provider:
        value.ocrProvider != null
          ? OcrProviderConfigSerializer.serialize(value.ocrProvider)
          : value.ocrProvider,
      pipeline_type: PipelineTypeSerializer.serialize(value.pipelineType),
      schedule: value.schedule,
      source: FileSorterSourceConfigSerializer.serialize(value.source),
      split_by_page: value.splitByPage,
    };
  },
};
