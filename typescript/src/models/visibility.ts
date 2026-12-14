// this file is @generated
import { decodeString } from "../decode.js";
/** Who may use an Interface (ADR-0060 D5, invariant I2). */
export const Visibility = {
  Product: "product",
  Group: "group",
  Org: "org",
} as const;
export type Visibility = (typeof Visibility)[keyof typeof Visibility];

/** Converts `Visibility` values from (`parse`) and to (`serialize`) their JSON form. */
export const VisibilitySerializer = {
  parse(json: any, path = "$"): Visibility {
    return decodeString(json, path) as Visibility;
  },

  serialize(value: Visibility | (string & {})): any {
    return value;
  },
};
