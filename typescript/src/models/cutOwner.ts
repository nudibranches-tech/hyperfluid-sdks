// this file is @generated
import { decodeString } from "../decode.js";
/** Who cut the path, and so who may restore it. */
export const CutOwner = {
  Organization: "organization",
  Platform: "platform",
} as const;
export type CutOwner = (typeof CutOwner)[keyof typeof CutOwner];

/** Converts `CutOwner` values from (`parse`) and to (`serialize`) their JSON form. */
export const CutOwnerSerializer = {
  parse(json: any, path = "$"): CutOwner {
    return decodeString(json, path) as CutOwner;
  },

  serialize(value: CutOwner | (string & {})): any {
    return value;
  },
};
