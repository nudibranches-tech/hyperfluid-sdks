// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpExposureChangedLog,
  SftpExposureChangedLogSerializer,
} from "./sftpExposureChangedLog.js";
/**
 * An organization admin changed where the organization's SFTP front is
 * reachable from (ADR-0067 D2): publishing it opens the object storage
 * to the internet. Recorded before any zone is written, best-effort like
 * S3 session issuance: a platform without the audit pipeline still lets
 * the change through.
 */
export interface AuditLogEventSftpExposureChangedVariant {
  data: SftpExposureChangedLog;
  type: "sftp_exposure_changed";
}

/** Converts `AuditLogEventSftpExposureChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSftpExposureChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSftpExposureChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SftpExposureChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "sftp_exposure_changed")
          : "sftp_exposure_changed",
    };
  },

  serialize(value: AuditLogEventSftpExposureChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SftpExposureChangedLogSerializer.serialize(value.data),
      type: value.type ?? "sftp_exposure_changed",
    };
  },
};
