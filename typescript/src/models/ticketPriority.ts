// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How urgent the reporter (or the triaging admin) says it is. Advisory: it
 * orders the queue, it does not gate anything.
 */
export const TicketPriority = {
  Low: "low",
  Normal: "normal",
  High: "high",
  Urgent: "urgent",
} as const;
export type TicketPriority = (typeof TicketPriority)[keyof typeof TicketPriority];

/** Converts `TicketPriority` values from (`parse`) and to (`serialize`) their JSON form. */
export const TicketPrioritySerializer = {
  parse(json: any, path = "$"): TicketPriority {
    return decodeString(json, path) as TicketPriority;
  },

  serialize(value: TicketPriority | (string & {})): any {
    return value;
  },
};
