// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a Change does (ADR-0060 D13.1): it sorts the release notes and the board; the gates are the
 * same for every kind.
 */
export const ChangeKind = {
  Feature: "feature",
  Fix: "fix",
  Chore: "chore",
  Revert: "revert",
  Convention: "convention",
  Describe: "describe",
} as const;
export type ChangeKind = (typeof ChangeKind)[keyof typeof ChangeKind];

/** Converts `ChangeKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeKindSerializer = {
  parse(json: any, path = "$"): ChangeKind {
    return decodeString(json, path) as ChangeKind;
  },

  serialize(value: ChangeKind | (string & {})): any {
    return value;
  },
};
