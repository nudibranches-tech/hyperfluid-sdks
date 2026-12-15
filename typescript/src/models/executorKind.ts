// this file is @generated
import { decodeString } from "../decode.js";

export const ExecutorKind = {
  Ai: "ai",
  Human: "human",
} as const;
export type ExecutorKind = (typeof ExecutorKind)[keyof typeof ExecutorKind];

/** Converts `ExecutorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecutorKindSerializer = {
  parse(json: any, path = "$"): ExecutorKind {
    return decodeString(json, path) as ExecutorKind;
  },

  serialize(value: ExecutorKind | (string & {})): any {
    return value;
  },
};
