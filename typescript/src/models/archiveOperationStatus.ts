// this file is @generated

export const ArchiveOperationStatus = {
  Pending: "pending",
  Processing: "processing",
  Completed: "completed",
  Failed: "failed",
} as const;
export type ArchiveOperationStatus =
  | (typeof ArchiveOperationStatus)[keyof typeof ArchiveOperationStatus]
  | (string & {});

/** Converts `ArchiveOperationStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveOperationStatusSerializer = {
  parse(json: any): ArchiveOperationStatus {
    return json;
  },

  serialize(value: ArchiveOperationStatus): any {
    return value;
  },
};
