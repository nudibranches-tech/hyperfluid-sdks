// this file is @generated
import { decodeString } from "../decode.js";
/** A role a person holds on a product. */
export const PersonRole = {
  OwnerTeam: "owner_team",
  TechnicalTeam: "technical_team",
} as const;
export type PersonRole = (typeof PersonRole)[keyof typeof PersonRole];

/** Converts `PersonRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const PersonRoleSerializer = {
  parse(json: any, path = "$"): PersonRole {
    return decodeString(json, path) as PersonRole;
  },

  serialize(value: PersonRole | (string & {})): any {
    return value;
  },
};
