// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a decision came out as it did, as far as the caller may be told: the
 * layer of the policy that decided, never what it read.
 */
export const ExplainReason = {
  Allowed: "allowed",
  NoGrant: "no_grant",
  ExplicitDeny: "explicit_deny",
  GuardrailBlocked: "guardrail_blocked",
  Unavailable: "unavailable",
} as const;
export type ExplainReason = (typeof ExplainReason)[keyof typeof ExplainReason];

/** Converts `ExplainReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExplainReasonSerializer = {
  parse(json: any, path = "$"): ExplainReason {
    return decodeString(json, path) as ExplainReason;
  },

  serialize(value: ExplainReason | (string & {})): any {
    return value;
  },
};
