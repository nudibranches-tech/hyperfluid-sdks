// this file is @generated
import { decodeString } from "../decode.js";
/** Visibility scope of a secret. Immutable after creation. */
export const SecretScope = {
  Organization: "organization",
  User: "user",
} as const;
export type SecretScope = (typeof SecretScope)[keyof typeof SecretScope];

/** Converts `SecretScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretScopeSerializer = {
  parse(json: any, path = "$"): SecretScope {
    return decodeString(json, path) as SecretScope;
  },

  serialize(value: SecretScope | (string & {})): any {
    return value;
  },
};
