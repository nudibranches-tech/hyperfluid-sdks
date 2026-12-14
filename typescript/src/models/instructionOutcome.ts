// this file is @generated
import { decodeString } from "../decode.js";
/** What became of an instruction. */
export const InstructionOutcome = {
  Building: "building",
  Proposed: "proposed",
  NeedsChoice: "needs_choice",
  Answered: "answered",
} as const;
export type InstructionOutcome =
  (typeof InstructionOutcome)[keyof typeof InstructionOutcome];

/** Converts `InstructionOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionOutcomeSerializer = {
  parse(json: any, path = "$"): InstructionOutcome {
    return decodeString(json, path) as InstructionOutcome;
  },

  serialize(value: InstructionOutcome | (string & {})): any {
    return value;
  },
};
