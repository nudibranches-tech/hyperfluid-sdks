// this file is @generated
import { decodeString } from "../decode.js";
/** What a traffic series of an edge counts. */
export const TrafficScope = {
  Pair: "pair",
  SourceToWorld: "source_to_world",
  IntoDestination: "into_destination",
  Unsupported: "unsupported",
} as const;
export type TrafficScope = (typeof TrafficScope)[keyof typeof TrafficScope];

/** Converts `TrafficScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrafficScopeSerializer = {
  parse(json: any, path = "$"): TrafficScope {
    return decodeString(json, path) as TrafficScope;
  },

  serialize(value: TrafficScope | (string & {})): any {
    return value;
  },
};
