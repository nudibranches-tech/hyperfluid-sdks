// this file is @generated
import { decodeString } from "../decode.js";
/** Whether the map can be trusted to be complete. */
export const CollectorState = {
  Healthy: "healthy",
  Disabled: "disabled",
  Pending: "pending",
  Unavailable: "unavailable",
  Stale: "stale",
} as const;
export type CollectorState = (typeof CollectorState)[keyof typeof CollectorState];

/** Converts `CollectorState` values from (`parse`) and to (`serialize`) their JSON form. */
export const CollectorStateSerializer = {
  parse(json: any, path = "$"): CollectorState {
    return decodeString(json, path) as CollectorState;
  },

  serialize(value: CollectorState | (string & {})): any {
    return value;
  },
};
