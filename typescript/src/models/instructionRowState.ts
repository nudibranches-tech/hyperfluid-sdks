// this file is @generated
import { decodeString } from "../decode.js";
/** Where an instruction stands, as its row says. */
export const InstructionRowState = {
  Reading: "reading",
  Building: "building",
  Proposed: "proposed",
  NeedsChoice: "needs_choice",
  Failed: "failed",
  Answered: "answered",
} as const;
export type InstructionRowState =
  (typeof InstructionRowState)[keyof typeof InstructionRowState];

/** Converts `InstructionRowState` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionRowStateSerializer = {
  parse(json: any, path = "$"): InstructionRowState {
    return decodeString(json, path) as InstructionRowState;
  },

  serialize(value: InstructionRowState | (string & {})): any {
    return value;
  },
};
