// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What the ticket is about, chosen by the reporter. Used to route triage, not
 * to change behaviour.
 */
export const TicketCategory = {
  Technical: "technical",
  Billing: "billing",
  Quota: "quota",
  Bug: "bug",
  FeatureRequest: "feature_request",
  Other: "other",
} as const;
export type TicketCategory = (typeof TicketCategory)[keyof typeof TicketCategory];

/** Converts `TicketCategory` values from (`parse`) and to (`serialize`) their JSON form. */
export const TicketCategorySerializer = {
  parse(json: any, path = "$"): TicketCategory {
    return decodeString(json, path) as TicketCategory;
  },

  serialize(value: TicketCategory | (string & {})): any {
    return value;
  },
};
