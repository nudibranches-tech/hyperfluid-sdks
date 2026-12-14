// this file is @generated
import { decodeString } from "../decode.js";
/** What the model read the instruction as. */
export const InstructionKind = {
  Code: "code",
  Spec: "spec",
  Screen: "screen",
  Question: "question",
} as const;
export type InstructionKind = (typeof InstructionKind)[keyof typeof InstructionKind];

/** Converts `InstructionKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionKindSerializer = {
  parse(json: any, path = "$"): InstructionKind {
    return decodeString(json, path) as InstructionKind;
  },

  serialize(value: InstructionKind | (string & {})): any {
    return value;
  },
};
