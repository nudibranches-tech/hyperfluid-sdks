// this file is @generated
import {
  type OcrProviderConfigLocalVariant,
  OcrProviderConfigLocalVariantSerializer,
} from "./ocrProviderConfigLocalVariant.js";
import {
  type OcrProviderConfigMistralVariant,
  OcrProviderConfigMistralVariantSerializer,
} from "./ocrProviderConfigMistralVariant.js";

export interface OcrProviderConfigMistral extends OcrProviderConfigMistralVariant {
  type: "mistral";
}
export interface OcrProviderConfigLocal extends OcrProviderConfigLocalVariant {
  type: "local";
}

/** OCR provider configuration for PDF processing */
export type OcrProviderConfig = OcrProviderConfigMistral | OcrProviderConfigLocal;

/** Converts `OcrProviderConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const OcrProviderConfigSerializer = {
  parse(json: any): OcrProviderConfig {
    switch (json["type"]) {
      case "mistral":
        return {
          ...OcrProviderConfigMistralVariantSerializer.parse(json),
          type: "mistral",
        };
      case "local":
        return {
          ...OcrProviderConfigLocalVariantSerializer.parse(json),
          type: "local",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: OcrProviderConfig): any {
    switch (value.type) {
      case "mistral":
        return {
          ...OcrProviderConfigMistralVariantSerializer.serialize(value),
          type: "mistral",
        };
      case "local":
        return {
          ...OcrProviderConfigLocalVariantSerializer.serialize(value),
          type: "local",
        };
      default:
        return value;
    }
  },
};
