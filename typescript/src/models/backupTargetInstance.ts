// this file is @generated

export const BackupTargetInstance = {
  Primary: "primary",
  PreferStandby: "preferStandby",
} as const;
export type BackupTargetInstance =
  | (typeof BackupTargetInstance)[keyof typeof BackupTargetInstance]
  | (string & {});

/** Converts `BackupTargetInstance` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetInstanceSerializer = {
  parse(json: any): BackupTargetInstance {
    return json;
  },

  serialize(value: BackupTargetInstance): any {
    return value;
  },
};
