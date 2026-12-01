// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpSessionEventLog,
  SftpSessionEventLogSerializer,
} from "./sftpSessionEventLog.js";
/**
 * A connection-level event of the SFTP front (login, failed login, ban,
 * pre-auth refusal, disconnect), attributed to the organization whose
 * endpoint received the connection.
 */
export interface AuditLogEventSftpSessionVariant {
  data: SftpSessionEventLog;
  type: "sftp_session";
}

/** Converts `AuditLogEventSftpSessionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpSessionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpSessionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpSessionEventLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_session")
          : "sftp_session",
    };
  },

  serialize(value: AuditLogEventSftpSessionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpSessionEventLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_session",
    };
  },
};
