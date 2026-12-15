// this file is @generated
import { decodeString } from "../decode.js";
/** Who wrote a message of the session. */
export const TranscriptRole = {
  Prompt: "prompt",
  Builder: "builder",
} as const;
export type TranscriptRole = (typeof TranscriptRole)[keyof typeof TranscriptRole];

/** Converts `TranscriptRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptRoleSerializer = {
  parse(json: any, path = "$"): TranscriptRole {
    return decodeString(json, path) as TranscriptRole;
  },

  serialize(value: TranscriptRole | (string & {})): any {
    return value;
  },
};
