// this file is @generated

export const ArchiveOperationType = {
  Import: "import",
  Export: "export",
} as const;
export type ArchiveOperationType =
  | (typeof ArchiveOperationType)[keyof typeof ArchiveOperationType]
  | (string & {});

/** Converts `ArchiveOperationType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveOperationTypeSerializer = {
  parse(json: any): ArchiveOperationType {
    return json;
  },

  serialize(value: ArchiveOperationType): any {
    return value;
  },
};
