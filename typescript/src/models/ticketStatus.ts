// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where a ticket stands, from the point of view of who owes the next move.
 *
 * Not settable by a tenant and not settable by an admin except through the
 * explicit transitions: the value is otherwise derived from who wrote last
 * (see [`super::service`]). A hand-maintained status column stops describing
 * anything within a month.
 */
export const TicketStatus = {
  Open: "open",
  PendingSupport: "pending_support",
  PendingCustomer: "pending_customer",
  Resolved: "resolved",
  Closed: "closed",
} as const;
export type TicketStatus = (typeof TicketStatus)[keyof typeof TicketStatus];

/** Converts `TicketStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const TicketStatusSerializer = {
  parse(json: any, path = "$"): TicketStatus {
    return decodeString(json, path) as TicketStatus;
  },

  serialize(value: TicketStatus | (string & {})): any {
    return value;
  },
};
