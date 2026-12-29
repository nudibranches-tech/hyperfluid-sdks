// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArchiveTransferLog,
  ArchiveTransferLogSerializer,
} from "./archiveTransferLog.js";
/**
 * A principal asked for an archive export or import of a bucket, or
 * downloaded an export; or the platform expired a transit export. Carries ids and counts, never object keys.
 */
export interface AuditLogEventArchiveTransferVariant {
  data: ArchiveTransferLog;
  type: "archive_transfer";
}

/** Converts `AuditLogEventArchiveTransferVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArchiveTransferVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArchiveTransferVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArchiveTransferLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "archive_transfer")
          : "archive_transfer",
    };
  },

  serialize(value: AuditLogEventArchiveTransferVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArchiveTransferLogSerializer.serialize(value.data),
      type: value.type ?? "archive_transfer",
    };
  },
};
