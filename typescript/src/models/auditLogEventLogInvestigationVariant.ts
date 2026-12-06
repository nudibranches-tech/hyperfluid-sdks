// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type LogInvestigationLog,
  LogInvestigationLogSerializer,
} from "./logInvestigationLog.js";
/** A log investigation run was started, ended, deleted or purged, or called the model (ADR-0080). Ids and counts only. */
export interface AuditLogEventLogInvestigationVariant {
  data: LogInvestigationLog;
  type: "log_investigation";
}

/** Converts `AuditLogEventLogInvestigationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventLogInvestigationVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventLogInvestigationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: LogInvestigationLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "log_investigation")
          : "log_investigation",
    };
  },

  serialize(value: AuditLogEventLogInvestigationVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: LogInvestigationLogSerializer.serialize(value.data),
      type: value.type ?? "log_investigation",
    };
  },
};
