// this file is @generated
import { extraProperties } from "../json.js";
import {
  type WorkstationTerminalCommandLog,
  WorkstationTerminalCommandLogSerializer,
} from "./workstationTerminalCommandLog.js";
/**
 * A command line submitted in a dev workstation terminal. Same audience
 * and same exclusion as [`Self::WorkstationAgentRequest`].
 */
export interface AuditLogEventWorkstationTerminalCommandVariant {
  data: WorkstationTerminalCommandLog;
  type: "workstation_terminal_command";
}

/** Converts `AuditLogEventWorkstationTerminalCommandVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventWorkstationTerminalCommandVariantSerializer = {
  parse(json: any): AuditLogEventWorkstationTerminalCommandVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: WorkstationTerminalCommandLogSerializer.parse(json["data"]),
      type: json["type"] ?? "workstation_terminal_command",
    };
  },

  serialize(value: AuditLogEventWorkstationTerminalCommandVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: WorkstationTerminalCommandLogSerializer.serialize(value.data),
      type: value.type ?? "workstation_terminal_command",
    };
  },
};
