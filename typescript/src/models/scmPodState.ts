// this file is @generated
import { decodeString } from "../decode.js";
/** What the workstation's pod holds. */
export const ScmPodState = {
  Ok: "ok",
  Propagating: "propagating",
  Stale: "stale",
  AuthFailed: "auth_failed",
  Unreachable: "unreachable",
  NoHelper: "no_helper",
  NoToken: "no_token",
  NotRunning: "not_running",
  OriginMismatch: "origin_mismatch",
  Unknown: "unknown",
} as const;
export type ScmPodState = (typeof ScmPodState)[keyof typeof ScmPodState];

/** Converts `ScmPodState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmPodStateSerializer = {
  parse(json: any, path = "$"): ScmPodState {
    return decodeString(json, path) as ScmPodState;
  },

  serialize(value: ScmPodState | (string & {})): any {
    return value;
  },
};
