// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamFindingsExportedLog,
  RedTeamFindingsExportedLogSerializer,
} from "./redTeamFindingsExportedLog.js";
/**
 * A Red Team run's findings were exported (SARIF or JSON). Ids, the
 * format and a count: never a finding.
 */
export interface AuditLogEventRedTeamFindingsExportedVariant {
  data: RedTeamFindingsExportedLog;
  type: "red_team_findings_exported";
}

/** Converts `AuditLogEventRedTeamFindingsExportedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamFindingsExportedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamFindingsExportedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamFindingsExportedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_findings_exported")
          : "red_team_findings_exported",
    };
  },

  serialize(value: AuditLogEventRedTeamFindingsExportedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamFindingsExportedLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_findings_exported",
    };
  },
};
