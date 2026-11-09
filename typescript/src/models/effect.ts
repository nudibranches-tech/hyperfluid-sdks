// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether a grant confers or withdraws access. Deny is evaluated with strict
 * precedence: any matching deny overrides every allow (see the Rego).
 */
export const Effect = {
  Allow: "allow",
  Deny: "deny",
} as const;
export type Effect = (typeof Effect)[keyof typeof Effect];

/** Converts `Effect` values from (`parse`) and to (`serialize`) their JSON form. */
export const EffectSerializer = {
  parse(json: any, path = "$"): Effect {
    return decodeString(json, path) as Effect;
  },

  serialize(value: Effect | (string & {})): any {
    return value;
  },
};
