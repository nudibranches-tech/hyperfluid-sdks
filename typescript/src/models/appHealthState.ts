// this file is @generated
import { decodeString } from "../decode.js";
/** How the version in use runs. */
export const AppHealthState = {
  Ok: "ok",
  Down: "down",
  Unknown: "unknown",
  NotRunning: "not_running",
} as const;
export type AppHealthState = (typeof AppHealthState)[keyof typeof AppHealthState];

/** Converts `AppHealthState` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppHealthStateSerializer = {
  parse(json: any, path = "$"): AppHealthState {
    return decodeString(json, path) as AppHealthState;
  },

  serialize(value: AppHealthState | (string & {})): any {
    return value;
  },
};
