// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): AtlasPersona {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "label", "summary"]),
      id: decodeString(json["id"], path, "id"),
      label: AtlasLocalizedTextSerializer.parse(json["label"], decodePath(path, "label")),
      summary: AtlasLocalizedTextSerializer.parse(
        json["summary"],
        decodePath(path, "summary")
      ),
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
