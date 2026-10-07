// this file is @generated
/** Whether a discovered target is a GitHub organization or a user account. */
export const GithubConnectionTargetKind = {
  Organization: "organization",
  User: "user",
} as const;
export type GithubConnectionTargetKind =
  | (typeof GithubConnectionTargetKind)[keyof typeof GithubConnectionTargetKind]
  | (string & {});

/** Converts `GithubConnectionTargetKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionTargetKindSerializer = {
  parse(json: any): GithubConnectionTargetKind {
    return json;
  },

  serialize(value: GithubConnectionTargetKind): any {
    return value;
  },
};
