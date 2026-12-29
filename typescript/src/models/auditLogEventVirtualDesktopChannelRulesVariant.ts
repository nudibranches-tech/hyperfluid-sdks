// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualDesktopChannelRulesLog,
  VirtualDesktopChannelRulesLogSerializer,
} from "./virtualDesktopChannelRulesLog.js";
/**
 * An organization administrator replaced the organization's rule on the
 * session channels of its virtual desktops: which
 * rights and limits, before and after.
 */
export interface AuditLogEventVirtualDesktopChannelRulesVariant {
  data: VirtualDesktopChannelRulesLog;
  type: "virtual_desktop_channel_rules";
}

/** Converts `AuditLogEventVirtualDesktopChannelRulesVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVirtualDesktopChannelRulesVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVirtualDesktopChannelRulesVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VirtualDesktopChannelRulesLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "virtual_desktop_channel_rules")
          : "virtual_desktop_channel_rules",
    };
  },

  serialize(value: AuditLogEventVirtualDesktopChannelRulesVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VirtualDesktopChannelRulesLogSerializer.serialize(value.data),
      type: value.type ?? "virtual_desktop_channel_rules",
    };
  },
};
