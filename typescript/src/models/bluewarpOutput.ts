// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** The fixed output of increment 1, scaled in the page. */
export interface BluewarpOutput {
  fps: number;
  height: number;
  width: number;
}

/** Converts `BluewarpOutput` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpOutputSerializer = {
  parse(json: any, path = "$"): BluewarpOutput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fps", "height", "width"]),
      fps: decodeInteger(json["fps"], path, "fps"),
      height: decodeInteger(json["height"], path, "height"),
      width: decodeInteger(json["width"], path, "width"),
    };
  },

  serialize(value: BluewarpOutput): any {
    return {
      ...extraProperties(value, ["fps", "height", "width"]),
      fps: value.fps,
      height: value.height,
      width: value.width,
    };
  },
};
