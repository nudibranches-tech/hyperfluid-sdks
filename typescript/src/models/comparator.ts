// this file is @generated
/** Which side of the threshold is the bad side. */
export const Comparator = {
  Gt: "gt",
  Lt: "lt",
} as const;
export type Comparator = (typeof Comparator)[keyof typeof Comparator] | (string & {});

/** Converts `Comparator` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComparatorSerializer = {
  parse(json: any): Comparator {
    return json;
  },

  serialize(value: Comparator): any {
    return value;
  },
};
