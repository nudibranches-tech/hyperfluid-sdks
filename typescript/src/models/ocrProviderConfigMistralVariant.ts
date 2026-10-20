// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Use Mistral OCR API (api_key from ClassificationConfig.api_key) */
export interface OcrProviderConfigMistralVariant {
  type: "mistral";
}

/** Converts `OcrProviderConfigMistralVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const OcrProviderConfigMistralVariantSerializer = {
  parse(json: any, path = "$"): OcrProviderConfigMistralVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "mistral")
          : "mistral",
    };
  },

  serialize(value: OcrProviderConfigMistralVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "mistral",
    };
  },
};
