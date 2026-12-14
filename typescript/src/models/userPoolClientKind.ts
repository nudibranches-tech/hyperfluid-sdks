// this file is @generated
import { decodeString } from "../decode.js";

export const UserPoolClientKind = {
  Confidential: "Confidential",
  Public: "Public",
  Machine: "Machine",
} as const;
export type UserPoolClientKind =
  (typeof UserPoolClientKind)[keyof typeof UserPoolClientKind];

/** Converts `UserPoolClientKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolClientKindSerializer = {
  parse(json: any, path = "$"): UserPoolClientKind {
    return decodeString(json, path) as UserPoolClientKind;
  },

  serialize(value: UserPoolClientKind | (string & {})): any {
    return value;
  },
};
