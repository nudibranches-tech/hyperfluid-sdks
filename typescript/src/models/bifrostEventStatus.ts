// this file is @generated
import { decodeString } from "../decode.js";
/** Bifrost event outcome (ADR-0022 event contract `status` field). */
export const BifrostEventStatus = {
  Ok: "ok",
  Error: "error",
} as const;
export type BifrostEventStatus =
  | (typeof BifrostEventStatus)[keyof typeof BifrostEventStatus]
  | (string & {});

/** Converts `BifrostEventStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostEventStatusSerializer = {
  parse(json: any, path = "$"): BifrostEventStatus {
    return decodeString(json, path);
  },

  serialize(value: BifrostEventStatus): any {
    return value;
  },
};
