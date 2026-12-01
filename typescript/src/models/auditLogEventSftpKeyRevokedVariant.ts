// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpKeyRevokedLog,
  SftpKeyRevokedLogSerializer,
} from "./sftpKeyRevokedLog.js";
/** An authorized SSH key of an SFTP account was revoked (fingerprint only). */
export interface AuditLogEventSftpKeyRevokedVariant {
  data: SftpKeyRevokedLog;
  type: "sftp_key_revoked";
}

/** Converts `AuditLogEventSftpKeyRevokedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpKeyRevokedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpKeyRevokedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpKeyRevokedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_key_revoked")
          : "sftp_key_revoked",
    };
  },

  serialize(value: AuditLogEventSftpKeyRevokedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpKeyRevokedLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_key_revoked",
    };
  },
};
