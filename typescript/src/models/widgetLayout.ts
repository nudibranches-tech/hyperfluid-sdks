// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Position and size on the dashboard's 12-column grid. */
export interface WidgetLayout {
  h: number;
  w: number;
  x: number;
  y: number;
}

/** Converts `WidgetLayout` values from (`parse`) and to (`serialize`) their JSON form. */
export const WidgetLayoutSerializer = {
  parse(json: any, path = "$"): WidgetLayout {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["h", "w", "x", "y"]),
      h: decodeInteger(json["h"], path, "h"),
      w: decodeInteger(json["w"], path, "w"),
      x: decodeInteger(json["x"], path, "x"),
      y: decodeInteger(json["y"], path, "y"),
    };
  },

  serialize(value: WidgetLayout): any {
    return {
      ...extraProperties(value, ["h", "w", "x", "y"]),
      h: value.h,
      w: value.w,
      x: value.x,
      y: value.y,
    };
  },
};
