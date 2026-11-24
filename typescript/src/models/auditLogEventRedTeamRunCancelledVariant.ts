// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamRunCancelledLog,
  RedTeamRunCancelledLogSerializer,
} from "./redTeamRunCancelledLog.js";
/** A Red Team run was cancelled by a member. */
export interface AuditLogEventRedTeamRunCancelledVariant {
  data: RedTeamRunCancelledLog;
  type: "red_team_run_cancelled";
}

/** Converts `AuditLogEventRedTeamRunCancelledVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamRunCancelledVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamRunCancelledVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamRunCancelledLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_run_cancelled")
          : "red_team_run_cancelled",
    };
  },

  serialize(value: AuditLogEventRedTeamRunCancelledVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamRunCancelledLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_run_cancelled",
    };
  },
};
