// this file is @generated
import { decodeString } from "../decode.js";
/** Where a component comes from: the design system, or the product's own code. */
export const ComponentOrigin = {
  Standard: "standard",
  Custom: "custom",
} as const;
export type ComponentOrigin = (typeof ComponentOrigin)[keyof typeof ComponentOrigin];

/** Converts `ComponentOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComponentOriginSerializer = {
  parse(json: any, path = "$"): ComponentOrigin {
    return decodeString(json, path) as ComponentOrigin;
  },

  serialize(value: ComponentOrigin | (string & {})): any {
    return value;
  },
};
