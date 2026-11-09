// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a discovered target is a GitHub organization or a user account. */
export const GithubConnectionTargetKind = {
  Organization: "organization",
  User: "user",
} as const;
export type GithubConnectionTargetKind =
  (typeof GithubConnectionTargetKind)[keyof typeof GithubConnectionTargetKind];

/** Converts `GithubConnectionTargetKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionTargetKindSerializer = {
  parse(json: any, path = "$"): GithubConnectionTargetKind {
    return decodeString(json, path) as GithubConnectionTargetKind;
  },

  serialize(value: GithubConnectionTargetKind | (string & {})): any {
    return value;
  },
};
