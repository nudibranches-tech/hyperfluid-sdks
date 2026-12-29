// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to an archive transfer. */
export const ArchiveTransferAction = {
  ExportRequested: "export_requested",
  ImportRequested: "import_requested",
  Downloaded: "downloaded",
  Expired: "expired",
} as const;
export type ArchiveTransferAction =
  (typeof ArchiveTransferAction)[keyof typeof ArchiveTransferAction];

/** Converts `ArchiveTransferAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveTransferActionSerializer = {
  parse(json: any, path = "$"): ArchiveTransferAction {
    return decodeString(json, path) as ArchiveTransferAction;
  },

  serialize(value: ArchiveTransferAction | (string & {})): any {
    return value;
  },
};
