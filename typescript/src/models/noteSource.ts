// this file is @generated
import { decodeString } from "../decode.js";

export const NoteSource = {
  Ai: "ai",
  Human: "human",
} as const;
export type NoteSource = (typeof NoteSource)[keyof typeof NoteSource];

/** Converts `NoteSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const NoteSourceSerializer = {
  parse(json: any, path = "$"): NoteSource {
    return decodeString(json, path) as NoteSource;
  },

  serialize(value: NoteSource | (string & {})): any {
    return value;
  },
};
