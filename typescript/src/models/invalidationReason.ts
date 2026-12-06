// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why an approval stopped counting. The approval moves to the record of
 * invalidated approvals; it is never deleted.
 */
export const InvalidationReason = {
  EligibilityLost: "eligibility_lost",
  Narrowed: "narrowed",
  MemberLeft: "member_left",
} as const;
export type InvalidationReason =
  (typeof InvalidationReason)[keyof typeof InvalidationReason];

/** Converts `InvalidationReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvalidationReasonSerializer = {
  parse(json: any, path = "$"): InvalidationReason {
    return decodeString(json, path) as InvalidationReason;
  },

  serialize(value: InvalidationReason | (string & {})): any {
    return value;
  },
};
