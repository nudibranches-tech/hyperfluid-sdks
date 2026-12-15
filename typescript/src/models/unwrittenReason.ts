// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a release carries no check for an Example, for the console to name and to point at what
 * to change.
 */
export const UnwrittenReason = {
  NoData: "no_data",
  NoModel: "no_model",
  NoAnswer: "no_answer",
  Refused: "refused",
  NotInTime: "not_in_time",
  Unreadable: "unreadable",
  Other: "other",
} as const;
export type UnwrittenReason = (typeof UnwrittenReason)[keyof typeof UnwrittenReason];

/** Converts `UnwrittenReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const UnwrittenReasonSerializer = {
  parse(json: any, path = "$"): UnwrittenReason {
    return decodeString(json, path) as UnwrittenReason;
  },

  serialize(value: UnwrittenReason | (string & {})): any {
    return value;
  },
};
