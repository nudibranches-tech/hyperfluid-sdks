// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The protocol an object-storage gateway decision was served over: `sftp` for the SFTP
 * front, `s3` for the S3 API (whose records carry no `protocol` at all).
 */
export const AuditLogProtocol = {
  S3: "s3",
  Sftp: "sftp",
} as const;
export type AuditLogProtocol = (typeof AuditLogProtocol)[keyof typeof AuditLogProtocol];

/** Converts `AuditLogProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogProtocolSerializer = {
  parse(json: any, path = "$"): AuditLogProtocol {
    return decodeString(json, path) as AuditLogProtocol;
  },

  serialize(value: AuditLogProtocol | (string & {})): any {
    return value;
  },
};
