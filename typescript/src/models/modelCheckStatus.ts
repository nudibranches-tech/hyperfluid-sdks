// this file is @generated
import { decodeString } from "../decode.js";
/** What the check of a model came to. */
export const ModelCheckStatus = {
  Accepted: "accepted",
  Refused: "refused",
  SecretMissing: "secret_missing",
  NotReady: "not_ready",
  Unsupported: "unsupported",
  Unchecked: "unchecked",
} as const;
export type ModelCheckStatus = (typeof ModelCheckStatus)[keyof typeof ModelCheckStatus];

/** Converts `ModelCheckStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelCheckStatusSerializer = {
  parse(json: any, path = "$"): ModelCheckStatus {
    return decodeString(json, path) as ModelCheckStatus;
  },

  serialize(value: ModelCheckStatus | (string & {})): any {
    return value;
  },
};
