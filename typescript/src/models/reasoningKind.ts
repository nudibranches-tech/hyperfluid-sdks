// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How a model's effort choices are best presented: a ladder of `levels`, or an
 * on/off `toggle` (every effort maps to a boolean at the reasoning key).
 */
export const ReasoningKind = {
  Levels: "levels",
  Toggle: "toggle",
} as const;
export type ReasoningKind = (typeof ReasoningKind)[keyof typeof ReasoningKind];

/** Converts `ReasoningKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReasoningKindSerializer = {
  parse(json: any, path = "$"): ReasoningKind {
    return decodeString(json, path) as ReasoningKind;
  },

  serialize(value: ReasoningKind | (string & {})): any {
    return value;
  },
};
