// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualDesktopSessionLog,
  VirtualDesktopSessionLogSerializer,
} from "./virtualDesktopSessionLog.js";
/**
 * A step of a virtual desktop session (ADR-0078): its authorization,
 * its start and end on the gateway, or a break-glass use of the VNC
 * console of someone else's desktop. Never carries a credential or a
 * token.
 */
export interface AuditLogEventVirtualDesktopSessionVariant {
  data: VirtualDesktopSessionLog;
  type: "virtual_desktop_session";
}

/** Converts `AuditLogEventVirtualDesktopSessionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVirtualDesktopSessionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVirtualDesktopSessionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VirtualDesktopSessionLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "virtual_desktop_session")
          : "virtual_desktop_session",
    };
  },

  serialize(value: AuditLogEventVirtualDesktopSessionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VirtualDesktopSessionLogSerializer.serialize(value.data),
      type: value.type ?? "virtual_desktop_session",
    };
  },
};
