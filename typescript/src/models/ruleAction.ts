// this file is @generated
import { decodeString } from "../decode.js";
/** What a history row records. */
export const RuleAction = {
  Seeded: "seeded",
  Created: "created",
  Updated: "updated",
  Deleted: "deleted",
} as const;
export type RuleAction = (typeof RuleAction)[keyof typeof RuleAction];

/** Converts `RuleAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleActionSerializer = {
  parse(json: any, path = "$"): RuleAction {
    return decodeString(json, path) as RuleAction;
  },

  serialize(value: RuleAction | (string & {})): any {
    return value;
  },
};
