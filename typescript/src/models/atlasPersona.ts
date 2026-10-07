// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AtlasLocalizedText,
  AtlasLocalizedTextSerializer,
} from "./atlasLocalizedText.js";

export interface AtlasPersona {
  id: string;
  label: AtlasLocalizedText;
  summary: AtlasLocalizedText;
}

/** Converts `AtlasPersona` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasPersonaSerializer = {
  parse(json: any): AtlasPersona {
    return {
      ...extraProperties(json, ["id", "label", "summary"]),
      id: json["id"],
      label: AtlasLocalizedTextSerializer.parse(json["label"]),
      summary: AtlasLocalizedTextSerializer.parse(json["summary"]),
    };
  },

  serialize(value: AtlasPersona): any {
    return {
      ...extraProperties(value, ["id", "label", "summary"]),
      id: value.id,
      label: AtlasLocalizedTextSerializer.serialize(value.label),
      summary: AtlasLocalizedTextSerializer.serialize(value.summary),
    };
  },
};
