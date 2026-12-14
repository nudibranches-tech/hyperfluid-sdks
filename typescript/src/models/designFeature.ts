// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A feature that holds Screens, for the list's groups. */
export interface DesignFeature {
  name: string;
  title?: string | null | undefined;
}

/** Converts `DesignFeature` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignFeatureSerializer = {
  parse(json: any, path = "$"): DesignFeature {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "title"]),
      name: decodeString(json["name"], path, "name"),
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: DesignFeature): any {
    return {
      ...extraProperties(value, ["name", "title"]),
      name: value.name,
      title: value.title,
    };
  },
};
