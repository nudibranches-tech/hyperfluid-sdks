// this file is @generated

export const BackupPolicy = {
  Automated: "automated",
  Manual: "manual",
} as const;
export type BackupPolicy =
  | (typeof BackupPolicy)[keyof typeof BackupPolicy]
  | (string & {});

/** Converts `BackupPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupPolicySerializer = {
  parse(json: any): BackupPolicy {
    return json;
  },

  serialize(value: BackupPolicy): any {
    return value;
  },
};
