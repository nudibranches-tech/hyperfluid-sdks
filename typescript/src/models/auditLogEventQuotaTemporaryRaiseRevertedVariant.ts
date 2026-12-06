// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type QuotaTemporaryRaiseRevertedLog,
  QuotaTemporaryRaiseRevertedLogSerializer,
} from "./quotaTemporaryRaiseRevertedLog.js";
/** A time-limited quota raise came to its end: the limit went back, or it had been changed and a platform admin must look. */
export interface AuditLogEventQuotaTemporaryRaiseRevertedVariant {
  data: QuotaTemporaryRaiseRevertedLog;
  type: "quota_temporary_raise_reverted";
}

/** Converts `AuditLogEventQuotaTemporaryRaiseRevertedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventQuotaTemporaryRaiseRevertedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventQuotaTemporaryRaiseRevertedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: QuotaTemporaryRaiseRevertedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "quota_temporary_raise_reverted")
          : "quota_temporary_raise_reverted",
    };
  },

  serialize(value: AuditLogEventQuotaTemporaryRaiseRevertedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: QuotaTemporaryRaiseRevertedLogSerializer.serialize(value.data),
      type: value.type ?? "quota_temporary_raise_reverted",
    };
  },
};
