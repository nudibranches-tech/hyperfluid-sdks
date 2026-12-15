// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How far a Plan reaches (ADR-0060 D13.3). A contained Plan is made and run in one action ("Build
 * it") by the author; a cross-boundary one is made by the product's architect first, then built.
 * Neither is approved: approvals are the catalog's rules', on the version.
 */
export const PlanScope = {
  Contained: "contained",
  CrossBoundary: "cross_boundary",
} as const;
export type PlanScope = (typeof PlanScope)[keyof typeof PlanScope];

/** Converts `PlanScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanScopeSerializer = {
  parse(json: any, path = "$"): PlanScope {
    return decodeString(json, path) as PlanScope;
  },

  serialize(value: PlanScope | (string & {})): any {
    return value;
  },
};
