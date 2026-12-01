// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type SftpKeyAddedLog, SftpKeyAddedLogSerializer } from "./sftpKeyAddedLog.js";
/** An SSH key was authorized on an SFTP account (fingerprint only). */
export interface AuditLogEventSftpKeyAddedVariant {
  data: SftpKeyAddedLog;
  type: "sftp_key_added";
}

/** Converts `AuditLogEventSftpKeyAddedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpKeyAddedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpKeyAddedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpKeyAddedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_key_added")
          : "sftp_key_added",
    };
  },

  serialize(value: AuditLogEventSftpKeyAddedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpKeyAddedLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_key_added",
    };
  },
};
