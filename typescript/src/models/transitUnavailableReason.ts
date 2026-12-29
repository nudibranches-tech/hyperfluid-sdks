// this file is @generated
import { decodeString } from "../decode.js";
/** Why an environment has no usable transit bucket. */
export const TransitUnavailableReason = {
  NotProvisioned: "not_provisioned",
  NotReady: "not_ready",
  OtherZone: "other_zone",
  Disabled: "disabled",
} as const;
export type TransitUnavailableReason =
  (typeof TransitUnavailableReason)[keyof typeof TransitUnavailableReason];

/** Converts `TransitUnavailableReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const TransitUnavailableReasonSerializer = {
  parse(json: any, path = "$"): TransitUnavailableReason {
    return decodeString(json, path) as TransitUnavailableReason;
  },

  serialize(value: TransitUnavailableReason | (string & {})): any {
    return value;
  },
};
