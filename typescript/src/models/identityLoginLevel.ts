// this file is @generated
import { decodeString } from "../decode.js";
/** What a member may do in the database. */
export const IdentityLoginLevel = {
  Viewer: "viewer",
  Editor: "editor",
} as const;
export type IdentityLoginLevel =
  (typeof IdentityLoginLevel)[keyof typeof IdentityLoginLevel];

/** Converts `IdentityLoginLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityLoginLevelSerializer = {
  parse(json: any, path = "$"): IdentityLoginLevel {
    return decodeString(json, path) as IdentityLoginLevel;
  },

  serialize(value: IdentityLoginLevel | (string & {})): any {
    return value;
  },
};
