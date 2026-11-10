// this file is @generated
import { decodeString } from "../decode.js";
/** The network situation a rule may require of the workload. */
export const NetworkCondition = {
  InternetIngress: "internet_ingress",
  InternetEgress: "internet_egress",
  InternetAny: "internet_any",
} as const;
export type NetworkCondition = (typeof NetworkCondition)[keyof typeof NetworkCondition];

/** Converts `NetworkCondition` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkConditionSerializer = {
  parse(json: any, path = "$"): NetworkCondition {
    return decodeString(json, path) as NetworkCondition;
  },

  serialize(value: NetworkCondition | (string & {})): any {
    return value;
  },
};
