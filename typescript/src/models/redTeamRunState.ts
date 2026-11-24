// this file is @generated
import { decodeString } from "../decode.js";
/**
 * `red_team_runs.status`. `complete` and `incomplete` are the skill's two
 * terminal states; `failed` and `cancelled` are the platform's.
 */
export const RedTeamRunState = {
  Pending: "pending",
  Running: "running",
  Cancelling: "cancelling",
  Complete: "complete",
  Incomplete: "incomplete",
  Failed: "failed",
  Cancelled: "cancelled",
} as const;
export type RedTeamRunState = (typeof RedTeamRunState)[keyof typeof RedTeamRunState];

/** Converts `RedTeamRunState` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunStateSerializer = {
  parse(json: any, path = "$"): RedTeamRunState {
    return decodeString(json, path) as RedTeamRunState;
  },

  serialize(value: RedTeamRunState | (string & {})): any {
    return value;
  },
};
