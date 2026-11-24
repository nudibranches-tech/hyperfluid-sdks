// this file is @generated
import { decodeString } from "../decode.js";

export const RedTeamPrincipalKind = {
  User: "user",
  ServiceAccount: "service_account",
} as const;
export type RedTeamPrincipalKind =
  (typeof RedTeamPrincipalKind)[keyof typeof RedTeamPrincipalKind];

/** Converts `RedTeamPrincipalKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamPrincipalKindSerializer = {
  parse(json: any, path = "$"): RedTeamPrincipalKind {
    return decodeString(json, path) as RedTeamPrincipalKind;
  },

  serialize(value: RedTeamPrincipalKind | (string & {})): any {
    return value;
  },
};
