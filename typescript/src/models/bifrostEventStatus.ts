// this file is @generated
import { decodeString } from "../decode.js";
/** Bifrost event outcome. */
export const BifrostEventStatus = {
  Ok: "ok",
  Error: "error",
} as const;
export type BifrostEventStatus =
  (typeof BifrostEventStatus)[keyof typeof BifrostEventStatus];

/** Converts `BifrostEventStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostEventStatusSerializer = {
  parse(json: any, path = "$"): BifrostEventStatus {
    return decodeString(json, path) as BifrostEventStatus;
  },

  serialize(value: BifrostEventStatus | (string & {})): any {
    return value;
  },
};
