// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamFindingHandedOffLog,
  RedTeamFindingHandedOffLogSerializer,
} from "./redTeamFindingHandedOffLog.js";

export interface AuditLogEventRedTeamFindingHandedOffVariant {
  data: RedTeamFindingHandedOffLog;
  type: "red_team_finding_handed_off";
}

/** Converts `AuditLogEventRedTeamFindingHandedOffVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamFindingHandedOffVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamFindingHandedOffVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamFindingHandedOffLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_finding_handed_off")
          : "red_team_finding_handed_off",
    };
  },

  serialize(value: AuditLogEventRedTeamFindingHandedOffVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamFindingHandedOffLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_finding_handed_off",
    };
  },
};
