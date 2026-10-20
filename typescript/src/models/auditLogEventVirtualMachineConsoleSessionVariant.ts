// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachineConsoleSessionLog,
  VirtualMachineConsoleSessionLogSerializer,
} from "./virtualMachineConsoleSessionLog.js";
/**
 * A browser console session (VNC or serial) on a virtual machine was
 * opened or closed. Recorded at both ends so a session's duration and the
 * reason it ended are on the ledger.
 */
export interface AuditLogEventVirtualMachineConsoleSessionVariant {
  data: VirtualMachineConsoleSessionLog;
  type: "virtual_machine_console_session";
}

/** Converts `AuditLogEventVirtualMachineConsoleSessionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVirtualMachineConsoleSessionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVirtualMachineConsoleSessionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VirtualMachineConsoleSessionLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "virtual_machine_console_session")
          : "virtual_machine_console_session",
    };
  },

  serialize(value: AuditLogEventVirtualMachineConsoleSessionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VirtualMachineConsoleSessionLogSerializer.serialize(value.data),
      type: value.type ?? "virtual_machine_console_session",
    };
  },
};
