// this file is @generated
import { extraProperties } from "../json.js";

export interface AtlasLocalizedText {
  en: string;
  fr: string;
}

/** Converts `AtlasLocalizedText` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasLocalizedTextSerializer = {
  parse(json: any): AtlasLocalizedText {
    return {
      ...extraProperties(json, ["en", "fr"]),
      en: json["en"],
      fr: json["fr"],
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
