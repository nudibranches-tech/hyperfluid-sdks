// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamRepositoryRegisteredLog,
  RedTeamRepositoryRegisteredLogSerializer,
} from "./redTeamRepositoryRegisteredLog.js";
/**
 * A repository was registered for Red Team audits (ADR-0066), with the
 * registrant's attestation that the organization may audit it. Ids and
 * the tracked ref only.
 */
export interface AuditLogEventRedTeamRepositoryRegisteredVariant {
  data: RedTeamRepositoryRegisteredLog;
  type: "red_team_repository_registered";
}

/** Converts `AuditLogEventRedTeamRepositoryRegisteredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRedTeamRepositoryRegisteredVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRedTeamRepositoryRegisteredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RedTeamRepositoryRegisteredLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "red_team_repository_registered")
          : "red_team_repository_registered",
    };
  },

  serialize(value: AuditLogEventRedTeamRepositoryRegisteredVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RedTeamRepositoryRegisteredLogSerializer.serialize(value.data),
      type: value.type ?? "red_team_repository_registered",
    };
  },
};
