// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How an approval counts. A kind that escalates collects `Endorse` rows: the
 * organization vouches for the request and the platform decides.
 */
export const ApprovalKind = {
  Approve: "approve",
  Endorse: "endorse",
} as const;
export type ApprovalKind = (typeof ApprovalKind)[keyof typeof ApprovalKind];

/** Converts `ApprovalKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalKindSerializer = {
  parse(json: any, path = "$"): ApprovalKind {
    return decodeString(json, path) as ApprovalKind;
  },

  serialize(value: ApprovalKind | (string & {})): any {
    return value;
  },
};
