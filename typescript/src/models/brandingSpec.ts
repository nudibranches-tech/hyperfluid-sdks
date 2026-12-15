// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface BrandingSpec {
  /** `#rrggbb`. Absent = platform default. */
  accentColor?: string | null | undefined;
}

/** Converts `BrandingSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const BrandingSpecSerializer = {
  parse(json: any, path = "$"): BrandingSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["accentColor"]),
      accentColor:
        json["accentColor"] != null
          ? decodeString(json["accentColor"], path, "accentColor")
          : json["accentColor"],
    };
  },

  serialize(value: BrandingSpec): any {
    return {
      ...extraProperties(value, ["accentColor"]),
      accentColor: value.accentColor,
    };
  },
};
