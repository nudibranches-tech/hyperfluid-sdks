// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What an account's login may do in its home. Stored as text, and mapped to
 * bucket grants by the extension (`hf_console_sftp::domain::access_grants`).
 */
export const SftpAccess = {
  UploadOnly: "upload_only",
  ReadOnly: "read_only",
  ReadWrite: "read_write",
} as const;
export type SftpAccess = (typeof SftpAccess)[keyof typeof SftpAccess];

/** Converts `SftpAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccessSerializer = {
  parse(json: any, path = "$"): SftpAccess {
    return decodeString(json, path) as SftpAccess;
  },

  serialize(value: SftpAccess | (string & {})): any {
    return value;
  },
};
