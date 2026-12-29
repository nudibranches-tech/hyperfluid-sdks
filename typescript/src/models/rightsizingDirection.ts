// this file is @generated
import { decodeString } from "../decode.js";
/** Whether this app's measured CPU usage is above or below what its current plan guarantees. */
export const RightsizingDirection = {
  UnderSized: "underSized",
  OverSized: "overSized",
} as const;
export type RightsizingDirection =
  (typeof RightsizingDirection)[keyof typeof RightsizingDirection];

/** Converts `RightsizingDirection` values from (`parse`) and to (`serialize`) their JSON form. */
export const RightsizingDirectionSerializer = {
  parse(json: any, path = "$"): RightsizingDirection {
    return decodeString(json, path) as RightsizingDirection;
  },

  serialize(value: RightsizingDirection | (string & {})): any {
    return value;
  },
};
