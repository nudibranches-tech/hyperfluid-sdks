// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What applying an approved permission or role request did to the access of
 * the requester (ADR-0077 cycle 2, B6). Stored in `requests.result` as
 * `applied_effect`, so the response tells the truth instead of the console
 * recomputing it from the clock.
 */
export const AppliedEffect = {
  Created: "created",
  Extended: "extended",
  MadePermanent: "made_permanent",
  AlreadyHeld: "already_held",
  OrgWideRole: "org_wide_role",
} as const;
export type AppliedEffect = (typeof AppliedEffect)[keyof typeof AppliedEffect];

/** Converts `AppliedEffect` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppliedEffectSerializer = {
  parse(json: any, path = "$"): AppliedEffect {
    return decodeString(json, path) as AppliedEffect;
  },

  serialize(value: AppliedEffect | (string & {})): any {
    return value;
  },
};
