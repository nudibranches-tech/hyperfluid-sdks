// this file is @generated
import { decodeString } from "../decode.js";

export const QuotaStatus = {
  Ok: "ok",
  Warning: "warning",
  Exceeded: "exceeded",
} as const;
export type QuotaStatus = (typeof QuotaStatus)[keyof typeof QuotaStatus];

/** Converts `QuotaStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaStatusSerializer = {
  parse(json: any, path = "$"): QuotaStatus {
    return decodeString(json, path) as QuotaStatus;
  },

  serialize(value: QuotaStatus | (string & {})): any {
    return value;
  },
};
