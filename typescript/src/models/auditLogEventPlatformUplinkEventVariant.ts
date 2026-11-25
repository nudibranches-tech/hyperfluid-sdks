// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PlatformUplinkEventLog,
  PlatformUplinkEventLogSerializer,
} from "./platformUplinkEventLog.js";
/**
 * A platform-level record of the platform uplink (ADR-0071): an admin
 * changed an uplink, or the uplink acted. Carries no organization.
 */
export interface AuditLogEventPlatformUplinkEventVariant {
  data: PlatformUplinkEventLog;
  type: "platform_uplink_event";
}

/** Converts `AuditLogEventPlatformUplinkEventVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventPlatformUplinkEventVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventPlatformUplinkEventVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: PlatformUplinkEventLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "platform_uplink_event")
          : "platform_uplink_event",
    };
  },

  serialize(value: AuditLogEventPlatformUplinkEventVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: PlatformUplinkEventLogSerializer.serialize(value.data),
      type: value.type ?? "platform_uplink_event",
    };
  },
};
