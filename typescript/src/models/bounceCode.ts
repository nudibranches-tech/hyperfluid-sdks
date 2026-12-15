// this file is @generated
import { decodeString } from "../decode.js";
/** Why an apply was sent back. */
export const BounceCode = {
  CodeConflict: "code_conflict",
  BuildFailed: "build_failed",
  ChecksFailed: "checks_failed",
  ItemConflict: "item_conflict",
  ApprovalsMoved: "approvals_moved",
  NotApplicable: "not_applicable",
} as const;
export type BounceCode = (typeof BounceCode)[keyof typeof BounceCode];

/** Converts `BounceCode` values from (`parse`) and to (`serialize`) their JSON form. */
export const BounceCodeSerializer = {
  parse(json: any, path = "$"): BounceCode {
    return decodeString(json, path) as BounceCode;
  },

  serialize(value: BounceCode | (string & {})): any {
    return value;
  },
};
