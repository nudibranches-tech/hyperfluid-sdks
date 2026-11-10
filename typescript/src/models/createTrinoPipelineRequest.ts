// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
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
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
import { type PipelineType, PipelineTypeSerializer } from "./pipelineType.js";
/** Trino-based pipeline request (Markitdown, HephaistosPdfeed, Labelizer, Omnifeed) */
export interface CreateTrinoPipelineRequest {
  classification?: ClassificationConfig | null | undefined;
  decision?: DecideStepConfig | null | undefined;
  metadataStorage: MetadataStorageConfig;
  ocrProvider?: OcrProviderConfig | null | undefined;
  pipeline: PipelineMetadata;
  pipelineType: PipelineType;
  source: FileSorterSourceConfig;
  /**
   * When true, adds a PageSplitter step after OCR to split documents by page markers.
   * The split pages are written to a table named `{table_name}_split_pages` in the same schema.
   */
  splitByPage?: boolean | undefined;
}

/** Converts `CreateTrinoPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateTrinoPipelineRequestSerializer = {
  parse(json: any, path = "$"): CreateTrinoPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "classification",
        "decision",
        "metadata_storage",
        "ocr_provider",
        "pipeline",
        "pipeline_type",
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
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      pipelineType: PipelineTypeSerializer.parse(
        json["pipeline_type"],
        decodePath(path, "pipeline_type")
      ),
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

  serialize(value: CreateTrinoPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "classification",
        "decision",
        "metadataStorage",
        "ocrProvider",
        "pipeline",
        "pipelineType",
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
      metadata_storage: MetadataStorageConfigSerializer.serialize(value.metadataStorage),
      ocr_provider:
        value.ocrProvider != null
          ? OcrProviderConfigSerializer.serialize(value.ocrProvider)
          : value.ocrProvider,
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      pipeline_type: PipelineTypeSerializer.serialize(value.pipelineType),
      source: FileSorterSourceConfigSerializer.serialize(value.source),
      split_by_page: value.splitByPage,
    };
  },
};
