// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamFindingTriagedLog,
  RedTeamFindingTriagedLogSerializer,
} from "./redTeamFindingTriagedLog.js";
/**
 * A member changed a Red Team finding's triage state, or recorded their
 * validation of a `needs_validation` lead. Ids and states only: the
 * reason stays in the module's triage trail.
 */
export interface AuditLogEventRedTeamFindingTriagedVariant {
  data: RedTeamFindingTriagedLog;
  type: "red_team_finding_triaged";
}

/** Converts `AuditLogEventRedTeamFindingTriagedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamFindingTriagedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamFindingTriagedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamFindingTriagedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_finding_triaged")
          : "red_team_finding_triaged",
    };
  },

  serialize(value: AuditLogEventRedTeamFindingTriagedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamFindingTriagedLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_finding_triaged",
    };
  },
};
