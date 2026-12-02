// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdRevisionLockedReason = {
  MultiSource: "multi_source",
  SourceHydrator: "source_hydrator",
} as const;
export type ArgocdRevisionLockedReason =
  (typeof ArgocdRevisionLockedReason)[keyof typeof ArgocdRevisionLockedReason];

/** Converts `ArgocdRevisionLockedReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdRevisionLockedReasonSerializer = {
  parse(json: any, path = "$"): ArgocdRevisionLockedReason {
    return decodeString(json, path) as ArgocdRevisionLockedReason;
  },

  serialize(value: ArgocdRevisionLockedReason | (string & {})): any {
    return value;
  },
};
