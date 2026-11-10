// this file is @generated
import { decodeString } from "../decode.js";
/** How an invitation's token reaches the invitee. */
export const InvitationDelivery = {
  Email: "email",
  Link: "link",
} as const;
export type InvitationDelivery =
  (typeof InvitationDelivery)[keyof typeof InvitationDelivery];

/** Converts `InvitationDelivery` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationDeliverySerializer = {
  parse(json: any, path = "$"): InvitationDelivery {
    return decodeString(json, path) as InvitationDelivery;
  },

  serialize(value: InvitationDelivery | (string & {})): any {
    return value;
  },
};
