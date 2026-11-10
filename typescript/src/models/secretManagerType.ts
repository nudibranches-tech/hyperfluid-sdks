// this file is @generated
import { decodeString } from "../decode.js";
/** Type of secret manager backend. */
export const SecretManagerType = {
  Controlplane: "controlplane",
} as const;
export type SecretManagerType =
  (typeof SecretManagerType)[keyof typeof SecretManagerType];

/** Converts `SecretManagerType` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretManagerTypeSerializer = {
  parse(json: any, path = "$"): SecretManagerType {
    return decodeString(json, path) as SecretManagerType;
  },

  serialize(value: SecretManagerType | (string & {})): any {
    return value;
  },
};
