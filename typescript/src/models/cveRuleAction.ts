// this file is @generated
import { decodeString } from "../decode.js";
/** What a member did to a CVE policy rule of their organization. */
export const CveRuleAction = {
  Created: "created",
  Updated: "updated",
  Deleted: "deleted",
} as const;
export type CveRuleAction = (typeof CveRuleAction)[keyof typeof CveRuleAction];

/** Converts `CveRuleAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const CveRuleActionSerializer = {
  parse(json: any, path = "$"): CveRuleAction {
    return decodeString(json, path) as CveRuleAction;
  },

  serialize(value: CveRuleAction | (string & {})): any {
    return value;
  },
};
