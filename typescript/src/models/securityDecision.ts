// this file is @generated
import { decodeString } from "../decode.js";
/** Security decision outcome. */
export const SecurityDecision = {
  Allow: "allow",
  Deny: "deny",
} as const;
export type SecurityDecision =
  | (typeof SecurityDecision)[keyof typeof SecurityDecision]
  | (string & {});

/** Converts `SecurityDecision` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityDecisionSerializer = {
  parse(json: any, path = "$"): SecurityDecision {
    return decodeString(json, path);
  },

  serialize(value: SecurityDecision): any {
    return value;
  },
};
