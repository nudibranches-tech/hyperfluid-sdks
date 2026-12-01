// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What an SFTP account's login may do, spelled like the console's SFTP
 * accounts API (`upload_only`, `read_only`, `read_write`).
 */
export const SftpAccessSetting = {
  UploadOnly: "upload_only",
  ReadOnly: "read_only",
  ReadWrite: "read_write",
} as const;
export type SftpAccessSetting =
  (typeof SftpAccessSetting)[keyof typeof SftpAccessSetting];

/** Converts `SftpAccessSetting` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccessSettingSerializer = {
  parse(json: any, path = "$"): SftpAccessSetting {
    return decodeString(json, path) as SftpAccessSetting;
  },

  serialize(value: SftpAccessSetting | (string & {})): any {
    return value;
  },
};
