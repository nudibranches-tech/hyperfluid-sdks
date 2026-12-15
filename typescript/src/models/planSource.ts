// this file is @generated
import { decodeString } from "../decode.js";
/** Where a Plan comes from. */
export const PlanSource = {
  Ai: "ai",
  Human: "human",
} as const;
export type PlanSource = (typeof PlanSource)[keyof typeof PlanSource];

/** Converts `PlanSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanSourceSerializer = {
  parse(json: any, path = "$"): PlanSource {
    return decodeString(json, path) as PlanSource;
  },

  serialize(value: PlanSource | (string & {})): any {
    return value;
  },
};
