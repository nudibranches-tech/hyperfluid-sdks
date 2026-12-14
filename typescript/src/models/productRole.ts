// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A responsibility on a node (ADR-0060 D13.6). The defaults keep who answers today: the owner
 * team holds every role but architect, which the steward team holds when there is one.
 */
export const ProductRole = {
  Analyst: "analyst",
  Architect: "architect",
  Developer: "developer",
  Tester: "tester",
  Reviewer: "reviewer",
  ReleaseManager: "release_manager",
  Ops: "ops",
} as const;
export type ProductRole = (typeof ProductRole)[keyof typeof ProductRole];

/** Converts `ProductRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductRoleSerializer = {
  parse(json: any, path = "$"): ProductRole {
    return decodeString(json, path) as ProductRole;
  },

  serialize(value: ProductRole | (string & {})): any {
    return value;
  },
};
