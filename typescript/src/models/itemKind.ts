// this file is @generated
import { decodeString } from "../decode.js";

export const ItemKind = {
  Purpose: "purpose",
  Need: "need",
  Example: "example",
  Rule: "rule",
  Access: "access",
  Screen: "screen",
  Entity: "entity",
  StateMachine: "state_machine",
  Hook: "hook",
  Interface: "interface",
  Decision: "decision",
  Provides: "provides",
  Uses: "uses",
  Resource: "resource",
  StoresIn: "stores_in",
  Role: "role",
  Journey: "journey",
  Term: "term",
} as const;
export type ItemKind = (typeof ItemKind)[keyof typeof ItemKind];

/** Converts `ItemKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemKindSerializer = {
  parse(json: any, path = "$"): ItemKind {
    return decodeString(json, path) as ItemKind;
  },

  serialize(value: ItemKind | (string & {})): any {
    return value;
  },
};
