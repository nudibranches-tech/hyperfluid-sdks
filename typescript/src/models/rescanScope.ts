// this file is @generated

export const RescanScope = {
  Digest: "digest",
  Workload: "workload",
  Organization: "organization",
} as const;
export type RescanScope = (typeof RescanScope)[keyof typeof RescanScope] | (string & {});

/** Converts `RescanScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const RescanScopeSerializer = {
  parse(json: any): RescanScope {
    return json;
  },

  serialize(value: RescanScope): any {
    return value;
  },
};
