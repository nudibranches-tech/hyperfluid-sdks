// this file is @generated
import { decodeString } from "../decode.js";
/** `helm_conversion_runs.status`. */
export const HelmConversionRunState = {
  Pending: "pending",
  Running: "running",
  Cancelling: "cancelling",
  Succeeded: "succeeded",
  Failed: "failed",
  Cancelled: "cancelled",
} as const;
export type HelmConversionRunState =
  (typeof HelmConversionRunState)[keyof typeof HelmConversionRunState];

/** Converts `HelmConversionRunState` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRunStateSerializer = {
  parse(json: any, path = "$"): HelmConversionRunState {
    return decodeString(json, path) as HelmConversionRunState;
  },

  serialize(value: HelmConversionRunState | (string & {})): any {
    return value;
  },
};
