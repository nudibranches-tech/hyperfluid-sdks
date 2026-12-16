// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject, decodeString } from "../decode.js";
/** What the Yggdrasil UI ships, parsed from its `tokens.css` ([`values::StyleDefaults::shipped`]). */
export interface StyleDefaults {
  colors: { [key: string]: string };
  densityPct: number;
  fontStack: string;
  radiusPx: number;
}

/** Converts `StyleDefaults` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleDefaultsSerializer = {
  parse(json: any, path = "$"): StyleDefaults {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["colors", "density_pct", "font_stack", "radius_px"]),
      colors: decodeMap(
        json["colors"],
        path,
        "colors",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      densityPct: decodeInteger(json["density_pct"], path, "density_pct"),
      fontStack: decodeString(json["font_stack"], path, "font_stack"),
      radiusPx: decodeInteger(json["radius_px"], path, "radius_px"),
    };
  },

  serialize(value: StyleDefaults): any {
    return {
      ...extraProperties(value, ["colors", "densityPct", "fontStack", "radiusPx"]),
      colors: value.colors,
      density_pct: value.densityPct,
      font_stack: value.fontStack,
      radius_px: value.radiusPx,
    };
  },
};
