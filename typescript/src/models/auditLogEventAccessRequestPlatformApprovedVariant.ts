// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestPlatformApprovedLog,
  AccessRequestPlatformApprovedLogSerializer,
} from "./accessRequestPlatformApprovedLog.js";
/** A platform admin approved an escalated access request. */
export interface AuditLogEventAccessRequestPlatformApprovedVariant {
  data: AccessRequestPlatformApprovedLog;
  type: "access_request_platform_approved";
}

/** Converts `AuditLogEventAccessRequestPlatformApprovedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestPlatformApprovedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestPlatformApprovedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestPlatformApprovedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "access_request_platform_approved")
          : "access_request_platform_approved",
    };
  },

  serialize(value: AuditLogEventAccessRequestPlatformApprovedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestPlatformApprovedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_platform_approved",
    };
  },
};
