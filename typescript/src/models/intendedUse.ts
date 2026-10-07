// this file is @generated
/** What the requester intends to use the trial for. */
export const IntendedUse = {
  Production: "production",
  Evaluation: "evaluation",
} as const;
export type IntendedUse = (typeof IntendedUse)[keyof typeof IntendedUse] | (string & {});

/** Converts `IntendedUse` values from (`parse`) and to (`serialize`) their JSON form. */
export const IntendedUseSerializer = {
  parse(json: any): IntendedUse {
    return json;
  },

  serialize(value: IntendedUse): any {
    return value;
  },
};
