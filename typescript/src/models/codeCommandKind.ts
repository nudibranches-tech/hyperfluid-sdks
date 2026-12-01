// this file is @generated
import { decodeString } from "../decode.js";

export const CodeCommandKind = {
  Command: "command",
  Skill: "skill",
} as const;
export type CodeCommandKind = (typeof CodeCommandKind)[keyof typeof CodeCommandKind];

/** Converts `CodeCommandKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeCommandKindSerializer = {
  parse(json: any, path = "$"): CodeCommandKind {
    return decodeString(json, path) as CodeCommandKind;
  },

  serialize(value: CodeCommandKind | (string & {})): any {
    return value;
  },
};
