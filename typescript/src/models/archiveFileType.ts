// this file is @generated

export const ArchiveFileType = {
  ApplicationZip: "application/zip",
} as const;
export type ArchiveFileType =
  | (typeof ArchiveFileType)[keyof typeof ArchiveFileType]
  | (string & {});

/** Converts `ArchiveFileType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveFileTypeSerializer = {
  parse(json: any): ArchiveFileType {
    return json;
  },

  serialize(value: ArchiveFileType): any {
    return value;
  },
};
