// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether the environment's task pods have a network path to a foreign row's
 * host and port, read from the egress the task pods resolve to.
 * Advisory only: never a control.
 */
export const ForeignConnectionReachability = {
  Open: "open",
  NoPath: "no_path",
  Unknown: "unknown",
} as const;
export type ForeignConnectionReachability =
  (typeof ForeignConnectionReachability)[keyof typeof ForeignConnectionReachability];

/** Converts `ForeignConnectionReachability` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForeignConnectionReachabilitySerializer = {
  parse(json: any, path = "$"): ForeignConnectionReachability {
    return decodeString(json, path) as ForeignConnectionReachability;
  },

  serialize(value: ForeignConnectionReachability | (string & {})): any {
    return value;
  },
};
