// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a reviewer decided on a proposed item: the organization's reviewers
 * accept, refuse or escalate; the cockpit accepts or refuses an escalated one.
 */
export const EgressReviewDecision = {
  Accepted: "accepted",
  Refused: "refused",
  Escalated: "escalated",
  CockpitAccepted: "cockpit_accepted",
  CockpitRefused: "cockpit_refused",
} as const;
export type EgressReviewDecision =
  (typeof EgressReviewDecision)[keyof typeof EgressReviewDecision];

/** Converts `EgressReviewDecision` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressReviewDecisionSerializer = {
  parse(json: any, path = "$"): EgressReviewDecision {
    return decodeString(json, path) as EgressReviewDecision;
  },

  serialize(value: EgressReviewDecision | (string & {})): any {
    return value;
  },
};
