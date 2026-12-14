// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The kinds an in-place edit writes: the functional items the drafted Spec carries, and on the
 * technical half the entities (with their fields) and the decisions (UX revision W3-E).
 */
export const EditKind = {
  Need: "need",
  Rule: "rule",
  Example: "example",
  Access: "access",
  Entity: "entity",
  Decision: "decision",
  Screen: "screen",
  Role: "role",
  Journey: "journey",
  Term: "term",
  Resource: "resource",
} as const;
export type EditKind = (typeof EditKind)[keyof typeof EditKind];

/** Converts `EditKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const EditKindSerializer = {
  parse(json: any, path = "$"): EditKind {
    return decodeString(json, path) as EditKind;
  },

  serialize(value: EditKind | (string & {})): any {
    return value;
  },
};
