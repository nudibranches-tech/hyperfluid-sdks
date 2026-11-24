// this file is @generated
import { decodeString } from "../decode.js";

export const PriorStatus = {
  New: "new",
  PriorConfirmedSameSource: "prior_confirmed_same_source",
  PriorConfirmedChangedSource: "prior_confirmed_changed_source",
  PriorNeedsValidation: "prior_needs_validation",
  PriorDeferred: "prior_deferred",
  PriorBlocked: "prior_blocked",
  PriorOutOfScope: "prior_out_of_scope",
  PriorCoveredSameSource: "prior_covered_same_source",
  PriorCoveredChangedSource: "prior_covered_changed_source",
  PriorRejectedClaimChanged: "prior_rejected_claim_changed",
  None: "none",
} as const;
export type PriorStatus = (typeof PriorStatus)[keyof typeof PriorStatus];

/** Converts `PriorStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const PriorStatusSerializer = {
  parse(json: any, path = "$"): PriorStatus {
    return decodeString(json, path) as PriorStatus;
  },

  serialize(value: PriorStatus | (string & {})): any {
    return value;
  },
};
