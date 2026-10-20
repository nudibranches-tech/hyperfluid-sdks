// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AtlasLocalizedText {
  en: string;
  fr: string;
}

/** Converts `AtlasLocalizedText` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasLocalizedTextSerializer = {
  parse(json: any, path = "$"): AtlasLocalizedText {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["en", "fr"]),
      en: decodeString(json["en"], path, "en"),
      fr: decodeString(json["fr"], path, "fr"),
    };
  },

  serialize(value: AtlasLocalizedText): any {
    return {
      ...extraProperties(value, ["en", "fr"]),
      en: value.en,
      fr: value.fr,
    };
  },
};
