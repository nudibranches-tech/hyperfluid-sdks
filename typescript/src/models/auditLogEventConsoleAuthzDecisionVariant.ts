// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): AuditLogEventConsoleAuthzDecisionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ConsoleAuthzDecisionLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "console_authz_decision")
          : "console_authz_decision",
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
