// this file is @generated
import { decodeString } from "../decode.js";
/** Whether the brokers answered. A list answers 200 with it set, instead of failing. */
export const KafkaGroupsReachability = {
  Reachable: "reachable",
  Unreachable: "unreachable",
  Sleeping: "sleeping",
} as const;
export type KafkaGroupsReachability =
  (typeof KafkaGroupsReachability)[keyof typeof KafkaGroupsReachability];

/** Converts `KafkaGroupsReachability` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaGroupsReachabilitySerializer = {
  parse(json: any, path = "$"): KafkaGroupsReachability {
    return decodeString(json, path) as KafkaGroupsReachability;
  },

  serialize(value: KafkaGroupsReachability | (string & {})): any {
    return value;
  },
};
