// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a row asks for. The three kinds of the Inbox's filters, and `act` for every other step a
 * person takes (Submit, Put on Staging, Put live…).
 */
export const InboxKind = {
  Approve: "approve",
  ApproveVersion: "approve_version",
  SignOff: "sign_off",
  Failing: "failing",
  Act: "act",
} as const;
export type InboxKind = (typeof InboxKind)[keyof typeof InboxKind];

/** Converts `InboxKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboxKindSerializer = {
  parse(json: any, path = "$"): InboxKind {
    return decodeString(json, path) as InboxKind;
  },

  serialize(value: InboxKind | (string & {})): any {
    return value;
  },
};
