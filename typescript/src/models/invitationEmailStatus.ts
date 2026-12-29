// this file is @generated
import { decodeString } from "../decode.js";
/** Outcome of the latest attempt to e-mail an invitation. */
export const InvitationEmailStatus = {
  Pending: "pending",
  Sent: "sent",
  Failed: "failed",
  NotConfigured: "not_configured",
} as const;
export type InvitationEmailStatus =
  (typeof InvitationEmailStatus)[keyof typeof InvitationEmailStatus];

/** Converts `InvitationEmailStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationEmailStatusSerializer = {
  parse(json: any, path = "$"): InvitationEmailStatus {
    return decodeString(json, path) as InvitationEmailStatus;
  },

  serialize(value: InvitationEmailStatus | (string & {})): any {
    return value;
  },
};
