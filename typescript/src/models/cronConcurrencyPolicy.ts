// this file is @generated
import { decodeString } from "../decode.js";
/** What a CronJob does when a run is still going at the next scheduled time. */
export const CronConcurrencyPolicy = {
  Allow: "Allow",
  Forbid: "Forbid",
  Replace: "Replace",
} as const;
export type CronConcurrencyPolicy =
  (typeof CronConcurrencyPolicy)[keyof typeof CronConcurrencyPolicy];

/** Converts `CronConcurrencyPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const CronConcurrencyPolicySerializer = {
  parse(json: any, path = "$"): CronConcurrencyPolicy {
    return decodeString(json, path) as CronConcurrencyPolicy;
  },

  serialize(value: CronConcurrencyPolicy | (string & {})): any {
    return value;
  },
};
