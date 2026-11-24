// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The run profile a requester chooses (`quick`, `standard`, `deep`). Also
 * `RedTeamRun.spec.profile` ([`super::crd`]), hence `JsonSchema`.
 */
export const RedTeamProfile = {
  Quick: "quick",
  Standard: "standard",
  Deep: "deep",
} as const;
export type RedTeamProfile = (typeof RedTeamProfile)[keyof typeof RedTeamProfile];

/** Converts `RedTeamProfile` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamProfileSerializer = {
  parse(json: any, path = "$"): RedTeamProfile {
    return decodeString(json, path) as RedTeamProfile;
  },

  serialize(value: RedTeamProfile | (string & {})): any {
    return value;
  },
};
