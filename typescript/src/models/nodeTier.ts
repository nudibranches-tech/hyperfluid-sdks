// this file is @generated
/**
 * Predefined resource tiers for the Dagster webserver/daemon pods.
 * Memory request and limit are always equal.
 */
export const NodeTier = {
  Nano: "nano",
  Micro: "micro",
  Small: "small",
  Medium: "medium",
  Large: "large",
} as const;
export type NodeTier = (typeof NodeTier)[keyof typeof NodeTier] | (string & {});

/** Converts `NodeTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const NodeTierSerializer = {
  parse(json: any): NodeTier {
    return json;
  },

  serialize(value: NodeTier): any {
    return value;
  },
};
