// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Where a finding is on the render, in CSS pixels of its width. */
export interface FindingBox {
  h: number;
  w: number;
  x: number;
  y: number;
}

/** Converts `FindingBox` values from (`parse`) and to (`serialize`) their JSON form. */
export const FindingBoxSerializer = {
  parse(json: any, path = "$"): FindingBox {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["h", "w", "x", "y"]),
      h: decodeInteger(json["h"], path, "h"),
      w: decodeInteger(json["w"], path, "w"),
      x: decodeInteger(json["x"], path, "x"),
      y: decodeInteger(json["y"], path, "y"),
    };
  },

  serialize(value: FindingBox): any {
    return {
      ...extraProperties(value, ["h", "w", "x", "y"]),
      h: value.h,
      w: value.w,
      x: value.x,
      y: value.y,
    };
  },
};
