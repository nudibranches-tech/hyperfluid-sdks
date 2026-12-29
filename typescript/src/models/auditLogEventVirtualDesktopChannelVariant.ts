// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualDesktopChannelLog,
  VirtualDesktopChannelLogSerializer,
} from "./virtualDesktopChannelLog.js";
/**
 * A channel fact a desktop's Bluewarp host recorded for a session: a clipboard or file transfer, sound started or
 * stopped, a shared folder attached, detached or used, a violation.
 * Sizes, hashes, names; never content.
 */
export interface AuditLogEventVirtualDesktopChannelVariant {
  data: VirtualDesktopChannelLog;
  type: "virtual_desktop_channel";
}

/** Converts `AuditLogEventVirtualDesktopChannelVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVirtualDesktopChannelVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVirtualDesktopChannelVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VirtualDesktopChannelLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "virtual_desktop_channel")
          : "virtual_desktop_channel",
    };
  },

  serialize(value: AuditLogEventVirtualDesktopChannelVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VirtualDesktopChannelLogSerializer.serialize(value.data),
      type: value.type ?? "virtual_desktop_channel",
    };
  },
};
