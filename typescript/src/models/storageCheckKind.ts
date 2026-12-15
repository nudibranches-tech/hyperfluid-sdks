// this file is @generated
import { decodeString } from "../decode.js";
/** One part of the organization's storage the tenant may see the state of. */
export const StorageCheckKind = {
  Organization: "organization",
  Storage: "storage",
  AccessPolicy: "access_policy",
  AccessTokens: "access_tokens",
  S3Gateway: "s3_gateway",
  Encryption: "encryption",
} as const;
export type StorageCheckKind = (typeof StorageCheckKind)[keyof typeof StorageCheckKind];

/** Converts `StorageCheckKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageCheckKindSerializer = {
  parse(json: any, path = "$"): StorageCheckKind {
    return decodeString(json, path) as StorageCheckKind;
  },

  serialize(value: StorageCheckKind | (string & {})): any {
    return value;
  },
};
