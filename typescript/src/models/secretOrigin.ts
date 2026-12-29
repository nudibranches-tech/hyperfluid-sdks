// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Who created a secret, as a list filter. Separates the credentials the platform creates for its
 * services from the ones people add.
 */
export const SecretOrigin = {
  User: "user",
  Platform: "platform",
} as const;
export type SecretOrigin = (typeof SecretOrigin)[keyof typeof SecretOrigin];

/** Converts `SecretOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretOriginSerializer = {
  parse(json: any, path = "$"): SecretOrigin {
    return decodeString(json, path) as SecretOrigin;
  },

  serialize(value: SecretOrigin | (string & {})): any {
    return value;
  },
};
