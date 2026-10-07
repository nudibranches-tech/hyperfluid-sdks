// this file is @generated
import { extraProperties } from "../json.js";
/** Use Mistral OCR API (api_key from ClassificationConfig.api_key) */
export interface OcrProviderConfigMistralVariant {
  type: "mistral";
}

/** Converts `OcrProviderConfigMistralVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const OcrProviderConfigMistralVariantSerializer = {
  parse(json: any): OcrProviderConfigMistralVariant {
    return {
      ...extraProperties(json, ["type"]),
      type: json["type"] ?? "mistral",
    };
  },

  serialize(value: OcrProviderConfigMistralVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "mistral",
    };
  },
};
