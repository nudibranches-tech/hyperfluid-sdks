// this file is @generated
import { decodeString } from "../decode.js";
/** Where an instruction stands. */
export const InstructionState = {
  Reading: "reading",
  NeedsChoice: "needs_choice",
  Proposed: "proposed",
  Kept: "kept",
  Dropped: "dropped",
  Working: "working",
  Done: "done",
  Failed: "failed",
  Stopped: "stopped",
  Answered: "answered",
} as const;
export type InstructionState = (typeof InstructionState)[keyof typeof InstructionState];

/** Converts `InstructionState` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionStateSerializer = {
  parse(json: any, path = "$"): InstructionState {
    return decodeString(json, path) as InstructionState;
  },

  serialize(value: InstructionState | (string & {})): any {
    return value;
  },
};
