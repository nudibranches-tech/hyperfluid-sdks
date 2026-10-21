// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): OcrProviderConfigLocalVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key",
        "api_key_secret",
        "model",
        "text_layer_fastpath",
        "type",
        "url",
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
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      textLayerFastpath:
        json["text_layer_fastpath"] != null
          ? decodeBoolean(json["text_layer_fastpath"], path, "text_layer_fastpath")
          : json["text_layer_fastpath"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "local")
          : "local",
      url: decodeString(json["url"], path, "url"),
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
