// this file is @generated
import { decodeString } from "../decode.js";
/** What creating the request would answer. */
export const PreviewOutcome = {
  Ready: "ready",
  NotEnoughApprovers: "not_enough_approvers",
  AlreadyOpen: "already_open",
  DifferentOpen: "different_open",
  TooManyOpen: "too_many_open",
  RateLimited: "rate_limited",
  Refused: "refused",
} as const;
export type PreviewOutcome = (typeof PreviewOutcome)[keyof typeof PreviewOutcome];

/** Converts `PreviewOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewOutcomeSerializer = {
  parse(json: any, path = "$"): PreviewOutcome {
    return decodeString(json, path) as PreviewOutcome;
  },

  serialize(value: PreviewOutcome | (string & {})): any {
    return value;
  },
};
