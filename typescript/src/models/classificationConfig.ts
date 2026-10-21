// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Label, LabelSerializer } from "./label.js";
import {
  type OcrProviderConfig,
  OcrProviderConfigSerializer,
} from "./ocrProviderConfig.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/** Classification configuration for AI processing */
export interface ClassificationConfig {
  /**
   * API key for the AI model (e.g., Mistral), as a literal.
   *
   * Optional since #3691: a caller may send `api_key_secret` instead, and
   * exactly one of the two is required. It stays a plain string so every
   * client written before the secret form keeps working unchanged.
   */
  apiKey?: string | null | undefined;
  apiKeySecret?: SecretRef | null | undefined;
  /** Document classification labels (supports both static and dynamic labels) */
  labels: Label[];
  /**
   * Hard cap on document content (in chars) sent to the LLM per request.
   * Oversize content is reduced via map-reduce summarization. Uses the
   * executor's library default (120_000) when absent.
   *
   * The cap is in characters while the model bounds its input in tokens, so
   * the safe value depends on the corpus: dense text (OCR'd accounting
   * tables, amounts, dates, accented French) costs more tokens per character
   * than the default assumes, and the default then overflows the context
   * window. Lower it for such a corpus; raise it for a wider-context model.
   */
  maxContentChars?: number | null | undefined;
  /**
   * Base URL for the model API. Defaults to Mistral API when not set.
   * Set to a vLLM/KServe endpoint for self-hosted models (e.g., "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1").
   */
  modelBaseUrl?: string | null | undefined;
  /** Model name (e.g., "mistral-large-latest") */
  modelName: string;
  ocrProvider?: OcrProviderConfig | null | undefined;
}

/** Converts `ClassificationConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const ClassificationConfigSerializer = {
  parse(json: any, path = "$"): ClassificationConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key",
        "api_key_secret",
        "labels",
        "max_content_chars",
        "model_base_url",
        "model_name",
        "ocr_provider",
      ]),
      apiKey:
        json["api_key"] != null
          ? decodeString(json["api_key"], path, "api_key")
          : json["api_key"],
      apiKeySecret:
        json["api_key_secret"] != null
          ? SecretRefSerializer.parse(
              json["api_key_secret"],
              decodePath(path, "api_key_secret")
            )
          : json["api_key_secret"],
      labels: decodeList(
        json["labels"],
        path,
        "labels",
        (item: any, p: string, i: number) => LabelSerializer.parse(item, decodePath(p, i))
      ),
      maxContentChars:
        json["max_content_chars"] != null
          ? decodeInteger(json["max_content_chars"], path, "max_content_chars")
          : json["max_content_chars"],
      modelBaseUrl:
        json["model_base_url"] != null
          ? decodeString(json["model_base_url"], path, "model_base_url")
          : json["model_base_url"],
      modelName: decodeString(json["model_name"], path, "model_name"),
      ocrProvider:
        json["ocr_provider"] != null
          ? OcrProviderConfigSerializer.parse(
              json["ocr_provider"],
              decodePath(path, "ocr_provider")
            )
          : json["ocr_provider"],
    };
  },

  serialize(value: ClassificationConfig): any {
    return {
      ...extraProperties(value, [
        "apiKey",
        "apiKeySecret",
        "labels",
        "maxContentChars",
        "modelBaseUrl",
        "modelName",
        "ocrProvider",
      ]),
      api_key: value.apiKey,
      api_key_secret:
        value.apiKeySecret != null
          ? SecretRefSerializer.serialize(value.apiKeySecret)
          : value.apiKeySecret,
      labels: value.labels.map((item: any) => LabelSerializer.serialize(item)),
      max_content_chars: value.maxContentChars,
      model_base_url: value.modelBaseUrl,
      model_name: value.modelName,
      ocr_provider:
        value.ocrProvider != null
          ? OcrProviderConfigSerializer.serialize(value.ocrProvider)
          : value.ocrProvider,
    };
  },
};
