// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type StyleFont, StyleFontSerializer } from "./styleFont.js";
/** What a designer sets. Every field is optional: absent means the Yggdrasil UI default. */
export interface StyleValues {
  colors?: { [key: string]: string } | undefined;
  /** 75 to 150, in steps of 5. */
  densityPct?: number | null | undefined;
  font?: StyleFont | null | undefined;
  /** 0 to 24 px. */
  radiusPx?: number | null | undefined;
}

/** Converts `StyleValues` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleValuesSerializer = {
  parse(json: any, path = "$"): StyleValues {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["colors", "density_pct", "font", "radius_px"]),
      colors:
        json["colors"] != null
          ? decodeMap(
              json["colors"],
              path,
              "colors",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : undefined,
      densityPct:
        json["density_pct"] != null
          ? decodeInteger(json["density_pct"], path, "density_pct")
          : json["density_pct"],
      font:
        json["font"] != null
          ? StyleFontSerializer.parse(json["font"], decodePath(path, "font"))
          : json["font"],
      radiusPx:
        json["radius_px"] != null
          ? decodeInteger(json["radius_px"], path, "radius_px")
          : json["radius_px"],
    };
  },

  serialize(value: StyleValues): any {
    return {
      ...extraProperties(value, ["colors", "densityPct", "font", "radiusPx"]),
      colors: value.colors,
      density_pct: value.densityPct,
      font: value.font != null ? StyleFontSerializer.serialize(value.font) : value.font,
      radius_px: value.radiusPx,
    };
  },
};
