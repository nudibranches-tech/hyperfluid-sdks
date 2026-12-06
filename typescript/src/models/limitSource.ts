// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Who is the reason a limit has its value: what the platform sells (the plan,
 * or a cap its operators set) or what the organization chose for itself.
 */
export const LimitSource = {
  Contract: "contract",
  Organization: "organization",
} as const;
export type LimitSource = (typeof LimitSource)[keyof typeof LimitSource];

/** Converts `LimitSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const LimitSourceSerializer = {
  parse(json: any, path = "$"): LimitSource {
    return decodeString(json, path) as LimitSource;
  },

  serialize(value: LimitSource | (string & {})): any {
    return value;
  },
};
