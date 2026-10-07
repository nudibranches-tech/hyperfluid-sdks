// this file is @generated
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
export type TicketCategory =
  | (typeof TicketCategory)[keyof typeof TicketCategory]
  | (string & {});

/** Converts `TicketCategory` values from (`parse`) and to (`serialize`) their JSON form. */
export const TicketCategorySerializer = {
  parse(json: any): TicketCategory {
    return json;
  },

  serialize(value: TicketCategory): any {
    return value;
  },
};
