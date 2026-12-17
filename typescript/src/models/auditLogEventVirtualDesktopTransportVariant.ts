// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualDesktopTransportLog,
  VirtualDesktopTransportLogSerializer,
} from "./virtualDesktopTransportLog.js";
/**
 * The per-desktop transport override changed (ADR-0094). No longer
 * written since ADR-0097 removed the override; kept so the rows written
 * before stay readable. Set, changed
 * or removed by the owner, or by a break-glass holder with a reason.
 */
export interface AuditLogEventVirtualDesktopTransportVariant {
  data: VirtualDesktopTransportLog;
  type: "virtual_desktop_transport";
}

/** Converts `AuditLogEventVirtualDesktopTransportVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVirtualDesktopTransportVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVirtualDesktopTransportVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VirtualDesktopTransportLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "virtual_desktop_transport")
          : "virtual_desktop_transport",
    };
  },

  serialize(value: AuditLogEventVirtualDesktopTransportVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VirtualDesktopTransportLogSerializer.serialize(value.data),
      type: value.type ?? "virtual_desktop_transport",
    };
  },
};
