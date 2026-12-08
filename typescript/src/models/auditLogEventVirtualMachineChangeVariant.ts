// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachineChangeLog,
  VirtualMachineChangeLogSerializer,
} from "./virtualMachineChangeLog.js";
/**
 * A principal changed a virtual machine's configuration through the
 * console: staged a hardware or layout change, requested the restart that
 * applies it, discarded it, or released the root disk (ADR-0079).
 */
export interface AuditLogEventVirtualMachineChangeVariant {
  data: VirtualMachineChangeLog;
  type: "virtual_machine_change";
}

/** Converts `AuditLogEventVirtualMachineChangeVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVirtualMachineChangeVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVirtualMachineChangeVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VirtualMachineChangeLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "virtual_machine_change")
          : "virtual_machine_change",
    };
  },

  serialize(value: AuditLogEventVirtualMachineChangeVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VirtualMachineChangeLogSerializer.serialize(value.data),
      type: value.type ?? "virtual_machine_change",
    };
  },
};
