// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamSettingsChangedLog,
  RedTeamSettingsChangedLogSerializer,
} from "./redTeamSettingsChangedLog.js";

export interface AuditLogEventRedTeamSettingsChangedVariant {
  data: RedTeamSettingsChangedLog;
  type: "red_team_settings_changed";
}

/** Converts `AuditLogEventRedTeamSettingsChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamSettingsChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamSettingsChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamSettingsChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_settings_changed")
          : "red_team_settings_changed",
    };
  },

  serialize(value: AuditLogEventRedTeamSettingsChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamSettingsChangedLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_settings_changed",
    };
  },
};
