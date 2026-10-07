// this file is @generated
import { extraProperties } from "../json.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/** Use a local vLLM OCR model (e.g. DeepSeek-OCR on GPU) */
export interface OcrProviderConfigLocalVariant {
  apiKey?: string | null | undefined;
  apiKeySecret?: SecretRef | null | undefined;
  model?: string | null | undefined;
  /**
   * When true, extract the embedded PDF text layer per page and skip OCR
   * for pages that already have enough text. Opt-in; defaults to false.
   */
  textLayerFastpath?: boolean | null | undefined;
  type: "local";
  url: string;
}

/** Converts `OcrProviderConfigLocalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const OcrProviderConfigLocalVariantSerializer = {
  parse(json: any): OcrProviderConfigLocalVariant {
    return {
      ...extraProperties(json, [
        "api_key",
        "api_key_secret",
        "model",
        "text_layer_fastpath",
        "type",
        "url",
      ]),
      apiKey: json["api_key"],
      apiKeySecret:
        json["api_key_secret"] != null
          ? SecretRefSerializer.parse(json["api_key_secret"])
          : json["api_key_secret"],
      model: json["model"],
      textLayerFastpath: json["text_layer_fastpath"],
      type: json["type"] ?? "local",
      url: json["url"],
    };
  },

  serialize(value: OcrProviderConfigLocalVariant): any {
    return {
      ...extraProperties(value, [
        "apiKey",
        "apiKeySecret",
        "model",
        "textLayerFastpath",
        "type",
        "url",
      ]),
      api_key: value.apiKey,
      api_key_secret:
        value.apiKeySecret != null
          ? SecretRefSerializer.serialize(value.apiKeySecret)
          : value.apiKeySecret,
      model: value.model,
      text_layer_fastpath: value.textLayerFastpath,
      type: value.type ?? "local",
      url: value.url,
    };
  },
};
