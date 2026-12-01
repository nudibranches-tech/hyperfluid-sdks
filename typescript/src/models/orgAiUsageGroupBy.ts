// this file is @generated
import { decodeString } from "../decode.js";
/** What an organization's usage is split on. */
export const OrgAiUsageGroupBy = {
  Model: "model",
  Principal: "principal",
} as const;
export type OrgAiUsageGroupBy =
  (typeof OrgAiUsageGroupBy)[keyof typeof OrgAiUsageGroupBy];

/** Converts `OrgAiUsageGroupBy` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgAiUsageGroupBySerializer = {
  parse(json: any, path = "$"): OrgAiUsageGroupBy {
    return decodeString(json, path) as OrgAiUsageGroupBy;
  },

  serialize(value: OrgAiUsageGroupBy | (string & {})): any {
    return value;
  },
};
