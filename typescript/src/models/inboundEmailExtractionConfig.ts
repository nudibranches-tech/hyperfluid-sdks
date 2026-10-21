// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MetadataStorageConfig,
  MetadataStorageConfigSerializer,
} from "./metadataStorageConfig.js";
import {
  type OcrProviderConfig,
  OcrProviderConfigSerializer,
} from "./ocrProviderConfig.js";
/** Optional extraction step appended after landing attachments to S3 in an inbound email pipeline */
export interface InboundEmailExtractionConfig {
  metadataStorage: MetadataStorageConfig;
  /** API key for Mistral OCR. Required when ocr_provider is Mistral (the default). */
  ocrApiKey?: string | null | undefined;
  ocrProvider?: OcrProviderConfig | null | undefined;
}

/** Converts `InboundEmailExtractionConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboundEmailExtractionConfigSerializer = {
  parse(json: any, path = "$"): InboundEmailExtractionConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["metadata_storage", "ocr_api_key", "ocr_provider"]),
      metadataStorage: MetadataStorageConfigSerializer.parse(
        json["metadata_storage"],
        decodePath(path, "metadata_storage")
      ),
      ocrApiKey:
        json["ocr_api_key"] != null
          ? decodeString(json["ocr_api_key"], path, "ocr_api_key")
          : json["ocr_api_key"],
      ocrProvider:
        json["ocr_provider"] != null
          ? OcrProviderConfigSerializer.parse(
              json["ocr_provider"],
              decodePath(path, "ocr_provider")
            )
          : json["ocr_provider"],
    };
  },

  serialize(value: InboundEmailExtractionConfig): any {
    return {
      ...extraProperties(value, ["metadataStorage", "ocrApiKey", "ocrProvider"]),
      metadata_storage: MetadataStorageConfigSerializer.serialize(value.metadataStorage),
      ocr_api_key: value.ocrApiKey,
      ocr_provider:
        value.ocrProvider != null
          ? OcrProviderConfigSerializer.serialize(value.ocrProvider)
          : value.ocrProvider,
    };
  },
};
