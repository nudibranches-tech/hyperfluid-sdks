// this file is @generated

export const RefStatus = {
  Pending: "pending",
  Done: "done",
  Failed: "failed",
  Skipped: "skipped",
} as const;
export type RefStatus = (typeof RefStatus)[keyof typeof RefStatus] | (string & {});

/** Converts `RefStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefStatusSerializer = {
  parse(json: any): RefStatus {
    return json;
  },

  serialize(value: RefStatus): any {
    return value;
  },
};
