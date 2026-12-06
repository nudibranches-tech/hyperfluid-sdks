// this file is @generated
import { decodeString } from "../decode.js";
/**
 * One reason a permission is risky. A permission carries zero or more; none
 * means an ordinary action.
 */
export const RiskTag = {
  ReadsData: "reads_data",
  ReadsSecrets: "reads_secrets",
  Deletes: "deletes",
  OwnerLevel: "owner_level",
  Billable: "billable",
  MintsDurable: "mints_durable",
  ChangesAccess: "changes_access",
} as const;
export type RiskTag = (typeof RiskTag)[keyof typeof RiskTag];

/** Converts `RiskTag` values from (`parse`) and to (`serialize`) their JSON form. */
export const RiskTagSerializer = {
  parse(json: any, path = "$"): RiskTag {
    return decodeString(json, path) as RiskTag;
  },

  serialize(value: RiskTag | (string & {})): any {
    return value;
  },
};
