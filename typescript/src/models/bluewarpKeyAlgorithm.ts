// this file is @generated
import { decodeString } from "../decode.js";
/**
 * `key_algorithm` of the mint body: the algorithm of the key the client
 * generated (WebCrypto, non-extractable).
 */
export const BluewarpKeyAlgorithm = {
  Ed25519: "Ed25519",
  Es256: "ES256",
} as const;
export type BluewarpKeyAlgorithm =
  (typeof BluewarpKeyAlgorithm)[keyof typeof BluewarpKeyAlgorithm];

/** Converts `BluewarpKeyAlgorithm` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpKeyAlgorithmSerializer = {
  parse(json: any, path = "$"): BluewarpKeyAlgorithm {
    return decodeString(json, path) as BluewarpKeyAlgorithm;
  },

  serialize(value: BluewarpKeyAlgorithm | (string & {})): any {
    return value;
  },
};
