// this file is @generated
import { decodeString } from "../decode.js";

export const HelmConversionDeliveryOutcome = {
  Opened: "opened",
  Existing: "existing",
  Skipped: "skipped",
  Failed: "failed",
} as const;
export type HelmConversionDeliveryOutcome =
  (typeof HelmConversionDeliveryOutcome)[keyof typeof HelmConversionDeliveryOutcome];

/** Converts `HelmConversionDeliveryOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionDeliveryOutcomeSerializer = {
  parse(json: any, path = "$"): HelmConversionDeliveryOutcome {
    return decodeString(json, path) as HelmConversionDeliveryOutcome;
  },

  serialize(value: HelmConversionDeliveryOutcome | (string & {})): any {
    return value;
  },
};
