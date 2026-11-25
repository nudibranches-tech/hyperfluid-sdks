// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a run ended `incomplete`, as served. The runner's own reasons are
 * named; any other value the bundle carried (it matches
 * `^[a-z0-9_]{1,64}$`, S1) is served as `other`, so the run response carries
 * no text chosen inside the pod.
 */
export const RedTeamIncompleteReason = {
  BudgetExhausted: "budget_exhausted",
  AgentDeadline: "agent_deadline",
  EngineExited: "engine_exited",
  ParentEndedWithoutTerminalState: "parent_ended_without_terminal_state",
  CoverageInvalid: "coverage_invalid",
  Other: "other",
} as const;
export type RedTeamIncompleteReason =
  (typeof RedTeamIncompleteReason)[keyof typeof RedTeamIncompleteReason];

/** Converts `RedTeamIncompleteReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamIncompleteReasonSerializer = {
  parse(json: any, path = "$"): RedTeamIncompleteReason {
    return decodeString(json, path) as RedTeamIncompleteReason;
  },

  serialize(value: RedTeamIncompleteReason | (string & {})): any {
    return value;
  },
};
