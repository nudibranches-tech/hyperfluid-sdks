// this file is @generated
import { decodeString } from "../decode.js";
/** Why a check produced no image. The app keeps running the last good one. */
export const ResolveFailureReason = {
  FetchFailed: "FetchFailed",
  CredentialNotFound: "CredentialNotFound",
  CredentialRejected: "CredentialRejected",
  RateLimited: "RateLimited",
  InvalidSource: "InvalidSource",
  FileNotFound: "FileNotFound",
  InvalidFile: "InvalidFile",
  PullSecretNotFound: "PullSecretNotFound",
  TooManyTags: "TooManyTags",
  NoMatchingTag: "NoMatchingTag",
} as const;
export type ResolveFailureReason =
  (typeof ResolveFailureReason)[keyof typeof ResolveFailureReason];

/** Converts `ResolveFailureReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolveFailureReasonSerializer = {
  parse(json: any, path = "$"): ResolveFailureReason {
    return decodeString(json, path) as ResolveFailureReason;
  },

  serialize(value: ResolveFailureReason | (string & {})): any {
    return value;
  },
};
