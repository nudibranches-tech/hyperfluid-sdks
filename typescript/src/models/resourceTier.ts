// this file is @generated
import { decodeString } from "../decode.js";
/** Predefined resource tiers for container apps. */
export const ResourceTier = {
  Nano: "nano",
  Micro: "micro",
  Small: "small",
  Medium: "medium",
  Large: "large",
  Xlarge: "xlarge",
  Value2xlarge: "2xlarge",
  Value4xlarge: "4xlarge",
} as const;
export type ResourceTier = (typeof ResourceTier)[keyof typeof ResourceTier];

/** Converts `ResourceTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceTierSerializer = {
  parse(json: any, path = "$"): ResourceTier {
    return decodeString(json, path) as ResourceTier;
  },

  serialize(value: ResourceTier | (string & {})): any {
    return value;
  },
};
