// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DraftVersion, DraftVersionSerializer } from "./draftVersion.js";
/**
 * A version of the app the draft is sliced into (version 1 is the one to try first). A
 * version written again replaces the one of its number.
 */
export interface DraftEventVersionVariant {
  type: "version";
  version: DraftVersion;
}

/** Converts `DraftEventVersionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventVersionVariantSerializer = {
  parse(json: any, path = "$"): DraftEventVersionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "version"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "version")
          : "version",
      version: DraftVersionSerializer.parse(json["version"], decodePath(path, "version")),
    };
  },

  serialize(value: DraftEventVersionVariant): any {
    return {
      ...extraProperties(value, ["type", "version"]),
      type: value.type ?? "version",
      version: DraftVersionSerializer.serialize(value.version),
    };
  },
};
