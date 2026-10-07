// this file is @generated
import { extraProperties } from "../json.js";
import {
  type PlatformAdminActionLog,
  PlatformAdminActionLogSerializer,
} from "./platformAdminActionLog.js";
/**
 * A platform administrator changed org-level commercial state from the
 * cockpit (plan, quota overrides, feature toggles). The actor is the
 * VALIDATED platform-realm JWT subject, recorded at the mutation site.
 */
export interface AuditLogEventPlatformAdminActionVariant {
  data: PlatformAdminActionLog;
  type: "platform_admin_action";
}

/** Converts `AuditLogEventPlatformAdminActionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventPlatformAdminActionVariantSerializer = {
  parse(json: any): AuditLogEventPlatformAdminActionVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: PlatformAdminActionLogSerializer.parse(json["data"]),
      type: json["type"] ?? "platform_admin_action",
    };
  },

  serialize(value: AuditLogEventPlatformAdminActionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: PlatformAdminActionLogSerializer.serialize(value.data),
      type: value.type ?? "platform_admin_action",
    };
  },
};
