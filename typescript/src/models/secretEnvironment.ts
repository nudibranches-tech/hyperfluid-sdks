// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which place's value of a `secret` resource a person sets: Staging's, Production's, or the one
 * every Preview of the product shares.
 */
export const SecretEnvironment = {
  Staging: "staging",
  Production: "production",
  Preview: "preview",
} as const;
export type SecretEnvironment =
  (typeof SecretEnvironment)[keyof typeof SecretEnvironment];

/** Converts `SecretEnvironment` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretEnvironmentSerializer = {
  parse(json: any, path = "$"): SecretEnvironment {
    return decodeString(json, path) as SecretEnvironment;
  },

  serialize(value: SecretEnvironment | (string & {})): any {
    return value;
  },
};
