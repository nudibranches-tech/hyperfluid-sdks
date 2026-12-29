// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/
 * triggerer pods. Memory request and limit are always equal.
 */
export const AirflowNodeTier = {
  Micro: "micro",
  Small: "small",
  Medium: "medium",
  Large: "large",
} as const;
export type AirflowNodeTier = (typeof AirflowNodeTier)[keyof typeof AirflowNodeTier];

/** Converts `AirflowNodeTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowNodeTierSerializer = {
  parse(json: any, path = "$"): AirflowNodeTier {
    return decodeString(json, path) as AirflowNodeTier;
  },

  serialize(value: AirflowNodeTier | (string & {})): any {
    return value;
  },
};
