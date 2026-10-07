// this file is @generated
/** Permission level granted to the user on the target database. */
export const PermissionLevel = {
  Viewer: "viewer",
  Editor: "editor",
} as const;
export type PermissionLevel =
  | (typeof PermissionLevel)[keyof typeof PermissionLevel]
  | (string & {});

/** Converts `PermissionLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionLevelSerializer = {
  parse(json: any): PermissionLevel {
    return json;
  },

  serialize(value: PermissionLevel): any {
    return value;
  },
};
