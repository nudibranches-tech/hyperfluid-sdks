// this file is @generated
import { decodeString } from "../decode.js";
/** Where a rule comes from. */
export const RuleOrigin = {
  Preset: "preset",
  Platform: "platform",
  Organization: "organization",
} as const;
export type RuleOrigin = (typeof RuleOrigin)[keyof typeof RuleOrigin];

/** Converts `RuleOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleOriginSerializer = {
  parse(json: any, path = "$"): RuleOrigin {
    return decodeString(json, path) as RuleOrigin;
  },

  serialize(value: RuleOrigin | (string & {})): any {
    return value;
  },
};
