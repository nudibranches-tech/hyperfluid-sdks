// this file is @generated
import { decodeString } from "../decode.js";

export const ScmRepoAccess = {
  Push: "push",
  Read: "read",
  None: "none",
  Unknown: "unknown",
} as const;
export type ScmRepoAccess = (typeof ScmRepoAccess)[keyof typeof ScmRepoAccess];

/** Converts `ScmRepoAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmRepoAccessSerializer = {
  parse(json: any, path = "$"): ScmRepoAccess {
    return decodeString(json, path) as ScmRepoAccess;
  },

  serialize(value: ScmRepoAccess | (string & {})): any {
    return value;
  },
};
