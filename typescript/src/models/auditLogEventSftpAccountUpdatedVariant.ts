// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpAccountUpdatedLog,
  SftpAccountUpdatedLogSerializer,
} from "./sftpAccountUpdatedLog.js";
/** An SFTP account's access, bucket, prefix or source restriction changed. */
export interface AuditLogEventSftpAccountUpdatedVariant {
  data: SftpAccountUpdatedLog;
  type: "sftp_account_updated";
}

/** Converts `AuditLogEventSftpAccountUpdatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpAccountUpdatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpAccountUpdatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpAccountUpdatedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_account_updated")
          : "sftp_account_updated",
    };
  },

  serialize(value: AuditLogEventSftpAccountUpdatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpAccountUpdatedLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_account_updated",
    };
  },
};
