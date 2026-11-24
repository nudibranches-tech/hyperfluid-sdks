// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamScheduleDisabledLog,
  RedTeamScheduleDisabledLogSerializer,
} from "./redTeamScheduleDisabledLog.js";
/**
 * A Red Team schedule was disabled because its owner no longer holds
 * `red_team:manage` on its environment (ADR-0066 D8, LIF-7).
 */
export interface AuditLogEventRedTeamScheduleDisabledVariant {
  data: RedTeamScheduleDisabledLog;
  type: "red_team_schedule_disabled";
}

/** Converts `AuditLogEventRedTeamScheduleDisabledVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamScheduleDisabledVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamScheduleDisabledVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamScheduleDisabledLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_schedule_disabled")
          : "red_team_schedule_disabled",
    };
  },

  serialize(value: AuditLogEventRedTeamScheduleDisabledVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamScheduleDisabledLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_schedule_disabled",
    };
  },
};
