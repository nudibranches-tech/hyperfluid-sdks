// this file is @generated
import { decodeString } from "../decode.js";

export const RunStatus = {
  Running: "running",
  WaitingForSession: "waiting_for_session",
  Paused: "paused",
  Finished: "finished",
} as const;
export type RunStatus = (typeof RunStatus)[keyof typeof RunStatus];

/** Converts `RunStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunStatusSerializer = {
  parse(json: any, path = "$"): RunStatus {
    return decodeString(json, path) as RunStatus;
  },

  serialize(value: RunStatus | (string & {})): any {
    return value;
  },
};
