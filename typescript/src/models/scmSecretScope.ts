// this file is @generated
import { decodeString } from "../decode.js";

export const ScmSecretScope = {
  Private: "private",
  Organization: "organization",
} as const;
export type ScmSecretScope = (typeof ScmSecretScope)[keyof typeof ScmSecretScope];

/** Converts `ScmSecretScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmSecretScopeSerializer = {
  parse(json: any, path = "$"): ScmSecretScope {
    return decodeString(json, path) as ScmSecretScope;
  },

  serialize(value: ScmSecretScope | (string & {})): any {
    return value;
  },
};
