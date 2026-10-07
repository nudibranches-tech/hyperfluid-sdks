// this file is @generated

export const SortDir = {
  Asc: "asc",
  Desc: "desc",
} as const;
export type SortDir = (typeof SortDir)[keyof typeof SortDir] | (string & {});

/** Converts `SortDir` values from (`parse`) and to (`serialize`) their JSON form. */
export const SortDirSerializer = {
  parse(json: any): SortDir {
    return json;
  },

  serialize(value: SortDir): any {
    return value;
  },
};
