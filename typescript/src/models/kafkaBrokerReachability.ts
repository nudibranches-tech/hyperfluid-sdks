// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaBrokerReachability = {
  Reachable: "reachable",
  Unreachable: "unreachable",
  Sleeping: "sleeping",
} as const;
export type KafkaBrokerReachability =
  (typeof KafkaBrokerReachability)[keyof typeof KafkaBrokerReachability];

/** Converts `KafkaBrokerReachability` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaBrokerReachabilitySerializer = {
  parse(json: any, path = "$"): KafkaBrokerReachability {
    return decodeString(json, path) as KafkaBrokerReachability;
  },

  serialize(value: KafkaBrokerReachability | (string & {})): any {
    return value;
  },
};
