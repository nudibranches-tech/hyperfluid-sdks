// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which way (if any) this app's measured CPU usage diverges from its
 * current plan — the banner variant for #3636's advisory surface.
 */
export const RightsizingDirection = {
  UnderSized: "underSized",
  OverSized: "overSized",
} as const;
export type RightsizingDirection =
  | (typeof RightsizingDirection)[keyof typeof RightsizingDirection]
  | (string & {});

/** Converts `RightsizingDirection` values from (`parse`) and to (`serialize`) their JSON form. */
export const RightsizingDirectionSerializer = {
  parse(json: any, path = "$"): RightsizingDirection {
    return decodeString(json, path);
  },

  serialize(value: RightsizingDirection): any {
    return value;
  },
};
