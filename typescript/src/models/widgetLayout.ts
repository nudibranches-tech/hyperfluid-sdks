// this file is @generated
import { extraProperties } from "../json.js";
/** Position and size on the dashboard's 12-column grid. */
export interface WidgetLayout {
  h: number;
  w: number;
  x: number;
  y: number;
}

/** Converts `WidgetLayout` values from (`parse`) and to (`serialize`) their JSON form. */
export const WidgetLayoutSerializer = {
  parse(json: any): WidgetLayout {
    return {
      ...extraProperties(json, ["h", "w", "x", "y"]),
      h: json["h"],
      w: json["w"],
      x: json["x"],
      y: json["y"],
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
