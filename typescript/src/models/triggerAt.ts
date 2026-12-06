// this file is @generated
import { decodeString } from "../decode.js";
/** When a manual run of a pipeline starts (ADR-0084 D17). */
export const TriggerAt = {
  Now: "now",
  Offpeak: "offpeak",
} as const;
export type TriggerAt = (typeof TriggerAt)[keyof typeof TriggerAt];

/** Converts `TriggerAt` values from (`parse`) and to (`serialize`) their JSON form. */
export const TriggerAtSerializer = {
  parse(json: any, path = "$"): TriggerAt {
    return decodeString(json, path) as TriggerAt;
  },

  serialize(value: TriggerAt | (string & {})): any {
    return value;
  },
};
