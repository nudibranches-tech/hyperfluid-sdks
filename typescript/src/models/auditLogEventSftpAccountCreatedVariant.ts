// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpAccountCreatedLog,
  SftpAccountCreatedLogSerializer,
} from "./sftpAccountCreatedLog.js";
/**
 * An SFTP account was created (ADR-0067 D7). Best-effort emitter,
 * recorded before the account is provisioned.
 */
export interface AuditLogEventSftpAccountCreatedVariant {
  data: SftpAccountCreatedLog;
  type: "sftp_account_created";
}

/** Converts `AuditLogEventSftpAccountCreatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpAccountCreatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpAccountCreatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpAccountCreatedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_account_created")
          : "sftp_account_created",
    };
  },

  serialize(value: AuditLogEventSftpAccountCreatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpAccountCreatedLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_account_created",
    };
  },
};
