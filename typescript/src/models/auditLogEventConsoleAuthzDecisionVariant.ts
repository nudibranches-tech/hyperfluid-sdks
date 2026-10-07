// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ConsoleAuthzDecisionLog,
  ConsoleAuthzDecisionLogSerializer,
} from "./consoleAuthzDecisionLog.js";

export interface AuditLogEventConsoleAuthzDecisionVariant {
  data: ConsoleAuthzDecisionLog;
  type: "console_authz_decision";
}

/** Converts `AuditLogEventConsoleAuthzDecisionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventConsoleAuthzDecisionVariantSerializer = {
  parse(json: any): AuditLogEventConsoleAuthzDecisionVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ConsoleAuthzDecisionLogSerializer.parse(json["data"]),
      type: json["type"] ?? "console_authz_decision",
    };
  },

  serialize(value: AuditLogEventConsoleAuthzDecisionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ConsoleAuthzDecisionLogSerializer.serialize(value.data),
      type: value.type ?? "console_authz_decision",
    };
  },
};
