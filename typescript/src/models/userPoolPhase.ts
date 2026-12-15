// this file is @generated
import { decodeString } from "../decode.js";

export const UserPoolPhase = {
  Provisioning: "Provisioning",
  Ready: "Ready",
  PolicyDenied: "PolicyDenied",
  Error: "Error",
} as const;
export type UserPoolPhase = (typeof UserPoolPhase)[keyof typeof UserPoolPhase];

/** Converts `UserPoolPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolPhaseSerializer = {
  parse(json: any, path = "$"): UserPoolPhase {
    return decodeString(json, path) as UserPoolPhase;
  },

  serialize(value: UserPoolPhase | (string & {})): any {
    return value;
  },
};
