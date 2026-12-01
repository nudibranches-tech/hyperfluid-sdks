// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpAccountDeletedLog,
  SftpAccountDeletedLogSerializer,
} from "./sftpAccountDeletedLog.js";
/** An SFTP account was deleted. */
export interface AuditLogEventSftpAccountDeletedVariant {
  data: SftpAccountDeletedLog;
  type: "sftp_account_deleted";
}

/** Converts `AuditLogEventSftpAccountDeletedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpAccountDeletedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpAccountDeletedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpAccountDeletedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_account_deleted")
          : "sftp_account_deleted",
    };
  },

  serialize(value: AuditLogEventSftpAccountDeletedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpAccountDeletedLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_account_deleted",
    };
  },
};
