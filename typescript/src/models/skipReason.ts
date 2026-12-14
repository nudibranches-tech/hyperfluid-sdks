// this file is @generated
import { decodeString } from "../decode.js";
/** Why an invariant was skipped: never a pass in disguise. */
export const SkipReason = {
  NothingToCheck: "nothing_to_check",
  NotCheckableYet: "not_checkable_yet",
} as const;
export type SkipReason = (typeof SkipReason)[keyof typeof SkipReason];

/** Converts `SkipReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkipReasonSerializer = {
  parse(json: any, path = "$"): SkipReason {
    return decodeString(json, path) as SkipReason;
  },

  serialize(value: SkipReason | (string & {})): any {
    return value;
  },
};
