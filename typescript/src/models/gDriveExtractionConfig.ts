// this file is @generated
import { extraProperties } from "../json.js";
import {
  type GDriveExtractionType,
  GDriveExtractionTypeSerializer,
} from "./gDriveExtractionType.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import {
  type OcrProviderConfig,
  OcrProviderConfigSerializer,
} from "./ocrProviderConfig.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/** Optional extraction step appended after the Copy step in a GDrive pipeline */
export interface GDriveExtractionConfig {
  extractionType: GDriveExtractionType;
  metadataStorage: MetadataStorageConfig;
  /**
   * API key for Mistral OCR, as a literal. Required when `ocr_provider` is
   * Mistral (the default) and `ocr_api_key_secret` is not set.
   */
  ocrApiKey?: string | null | undefined;
  ocrApiKeySecret?: SecretRef | null | undefined;
  ocrProvider?: OcrProviderConfig | null | undefined;
}

/** Converts `GDriveExtractionConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const GDriveExtractionConfigSerializer = {
  parse(json: any): GDriveExtractionConfig {
    return {
      ...extraProperties(json, [
        "extraction_type",
        "metadata_storage",
        "ocr_api_key",
        "ocr_api_key_secret",
        "ocr_provider",
      ]),
      extractionType: GDriveExtractionTypeSerializer.parse(json["extraction_type"]),
      metadataStorage: MetadataStorageConfigSerializer.parse(json["metadata_storage"]),
      ocrApiKey: json["ocr_api_key"],
      ocrApiKeySecret:
        json["ocr_api_key_secret"] != null
          ? SecretRefSerializer.parse(json["ocr_api_key_secret"])
          : json["ocr_api_key_secret"],
      ocrProvider:
        json["ocr_provider"] != null
          ? OcrProviderConfigSerializer.parse(json["ocr_provider"])
          : json["ocr_provider"],
    };
  },

  serialize(value: GDriveExtractionConfig): any {
    return {
      ...extraProperties(value, [
        "extractionType",
        "metadataStorage",
        "ocrApiKey",
        "ocrApiKeySecret",
        "ocrProvider",
      ]),
      extraction_type: GDriveExtractionTypeSerializer.serialize(value.extractionType),
      metadata_storage: MetadataStorageConfigSerializer.serialize(value.metadataStorage),
      ocr_api_key: value.ocrApiKey,
      ocr_api_key_secret:
        value.ocrApiKeySecret != null
          ? SecretRefSerializer.serialize(value.ocrApiKeySecret)
          : value.ocrApiKeySecret,
      ocr_provider:
        value.ocrProvider != null
          ? OcrProviderConfigSerializer.serialize(value.ocrProvider)
          : value.ocrProvider,
    };
  },
};
