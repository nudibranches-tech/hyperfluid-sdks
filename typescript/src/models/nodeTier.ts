// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Predefined resource tiers for managed PostgreSQL instances.
 * Memory limits are always equal to memory requests.
 */
export const NodeTier = {
  Nano: "nano",
  Micro: "micro",
  Small: "small",
  Medium: "medium",
  Large: "large",
  Xlarge: "xlarge",
} as const;
export type NodeTier = (typeof NodeTier)[keyof typeof NodeTier];

/** Converts `NodeTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const NodeTierSerializer = {
  parse(json: any, path = "$"): NodeTier {
    return decodeString(json, path) as NodeTier;
  },

  serialize(value: NodeTier | (string & {})): any {
    return value;
  },
};
