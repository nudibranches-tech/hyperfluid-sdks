// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamRunRequestedLog,
  RedTeamRunRequestedLogSerializer,
} from "./redTeamRunRequestedLog.js";
/**
 * A Red Team run was requested. Names its lineage and the organization
 * SCM secret the run will use, so every use of the organization's
 * credential names who asked.
 */
export interface AuditLogEventRedTeamRunRequestedVariant {
  data: RedTeamRunRequestedLog;
  type: "red_team_run_requested";
}

/** Converts `AuditLogEventRedTeamRunRequestedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamRunRequestedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamRunRequestedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamRunRequestedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_run_requested")
          : "red_team_run_requested",
    };
  },

  serialize(value: AuditLogEventRedTeamRunRequestedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamRunRequestedLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_run_requested",
    };
  },
};
