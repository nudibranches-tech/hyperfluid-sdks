// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Apply a published Style to a product: `None` is the latest version. */
export interface ApplyStyle {
  version?: number | null | undefined;
}

/** Converts `ApplyStyle` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyStyleSerializer = {
  parse(json: any, path = "$"): ApplyStyle {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["version"]),
      version:
        json["version"] != null
          ? decodeInteger(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: ApplyStyle): any {
    return {
      ...extraProperties(value, ["version"]),
      version: value.version,
    };
  },
};
