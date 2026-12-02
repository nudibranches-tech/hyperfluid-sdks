// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdReadOnlyReason = {
  ResourcesOutsideEnvironment: "resources_outside_environment",
} as const;
export type ArgocdReadOnlyReason =
  (typeof ArgocdReadOnlyReason)[keyof typeof ArgocdReadOnlyReason];

/** Converts `ArgocdReadOnlyReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdReadOnlyReasonSerializer = {
  parse(json: any, path = "$"): ArgocdReadOnlyReason {
    return decodeString(json, path) as ArgocdReadOnlyReason;
  },

  serialize(value: ArgocdReadOnlyReason | (string & {})): any {
    return value;
  },
};
