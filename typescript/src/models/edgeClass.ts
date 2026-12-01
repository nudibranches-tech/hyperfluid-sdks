// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The kind of traffic an edge carries, computed on the nodes the caller sees,
 * so it never reveals what a hidden end is. Clients decode it tolerantly.
 */
export const EdgeClass = {
  BetweenApps: "between_apps",
  PublicEntry: "public_entry",
  InternetEgress: "internet_egress",
  Platform: "platform",
  Restricted: "restricted",
} as const;
export type EdgeClass = (typeof EdgeClass)[keyof typeof EdgeClass];

/** Converts `EdgeClass` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeClassSerializer = {
  parse(json: any, path = "$"): EdgeClass {
    return decodeString(json, path) as EdgeClass;
  },

  serialize(value: EdgeClass | (string & {})): any {
    return value;
  },
};
