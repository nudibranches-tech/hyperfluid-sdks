// this file is @generated
import { decodeString } from "../decode.js";
/** Whether the availability chart has anything to show. */
export const AvailabilityState = {
  Ok: "ok",
  NoCapacityData: "no_capacity_data",
} as const;
export type AvailabilityState =
  (typeof AvailabilityState)[keyof typeof AvailabilityState];

/** Converts `AvailabilityState` values from (`parse`) and to (`serialize`) their JSON form. */
export const AvailabilityStateSerializer = {
  parse(json: any, path = "$"): AvailabilityState {
    return decodeString(json, path) as AvailabilityState;
  },

  serialize(value: AvailabilityState | (string & {})): any {
    return value;
  },
};
