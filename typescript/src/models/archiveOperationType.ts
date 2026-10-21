// this file is @generated
import { decodeString } from "../decode.js";

export const ArchiveOperationType = {
  Import: "import",
  Export: "export",
} as const;
export type ArchiveOperationType =
  | (typeof ArchiveOperationType)[keyof typeof ArchiveOperationType]
  | (string & {});

/** Converts `ArchiveOperationType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveOperationTypeSerializer = {
  parse(json: any, path = "$"): ArchiveOperationType {
    return decodeString(json, path);
  },

  serialize(value: ArchiveOperationType): any {
    return value;
  },
};
