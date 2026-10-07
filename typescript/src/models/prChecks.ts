// this file is @generated
/** Rolled-up CI status for a PR, derived from GitHub's `statusCheckRollup`. */
export const PrChecks = {
  None: "none",
  Pending: "pending",
  Success: "success",
  Failure: "failure",
} as const;
export type PrChecks = (typeof PrChecks)[keyof typeof PrChecks] | (string & {});

/** Converts `PrChecks` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrChecksSerializer = {
  parse(json: any): PrChecks {
    return json;
  },

  serialize(value: PrChecks): any {
    return value;
  },
};
