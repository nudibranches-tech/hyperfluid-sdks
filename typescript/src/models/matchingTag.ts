// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A tag the pattern matched, with the version it read. */
export interface MatchingTag {
  name: string;
  version: string;
}

/** Converts `MatchingTag` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatchingTagSerializer = {
  parse(json: any, path = "$"): MatchingTag {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "version"]),
      name: decodeString(json["name"], path, "name"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: MatchingTag): any {
    return {
      ...extraProperties(value, ["name", "version"]),
      name: value.name,
      version: value.version,
    };
  },
};
