// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DesktopTransport, DesktopTransportSerializer } from "./desktopTransport.js";
/**
 * Audit payload for a change of a desktop's transport override (ADR-0094).
 * Read only since ADR-0097: nothing writes it any more.
 * `None` on either side is "follow the default".
 */
export interface VirtualDesktopTransportLog {
  from?: (DesktopTransport | (string & {})) | null | undefined;
  /** The reason a break-glass holder gave. Absent for the owner. */
  reason?: string | null | undefined;
  to?: (DesktopTransport | (string & {})) | null | undefined;
  virtualMachineId: string;
}

/** Converts `VirtualDesktopTransportLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopTransportLogSerializer = {
  parse(json: any, path = "$"): VirtualDesktopTransportLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "reason", "to", "virtual_machine_id"]),
      from:
        json["from"] != null
          ? DesktopTransportSerializer.parse(json["from"], decodePath(path, "from"))
          : json["from"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      to:
        json["to"] != null
          ? DesktopTransportSerializer.parse(json["to"], decodePath(path, "to"))
          : json["to"],
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
    };
  },

  serialize(value: VirtualDesktopTransportLog): any {
    return {
      ...extraProperties(value, ["from", "reason", "to", "virtualMachineId"]),
      from:
        value.from != null
          ? DesktopTransportSerializer.serialize(value.from)
          : value.from,
      reason: value.reason,
      to: value.to != null ? DesktopTransportSerializer.serialize(value.to) : value.to,
      virtual_machine_id: value.virtualMachineId,
    };
  },
};
