// this file is @generated
import { decodeString } from "../decode.js";

export const ArchiveFileType = {
  ApplicationZip: "application/zip",
} as const;
export type ArchiveFileType =
  | (typeof ArchiveFileType)[keyof typeof ArchiveFileType]
  | (string & {});

/** Converts `ArchiveFileType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveFileTypeSerializer = {
  parse(json: any, path = "$"): ArchiveFileType {
    return decodeString(json, path);
  },

  serialize(value: ArchiveFileType): any {
    return value;
  },
};
