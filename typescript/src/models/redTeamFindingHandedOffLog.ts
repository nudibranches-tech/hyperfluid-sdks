// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a Red Team finding handed to a coding agent in the
 * caller's workstation (ADR-0066 S10). Ids only: never the finding's text,
 * never the prompt. The actor is the enclosing request's `oauth_id`.
 */
export interface RedTeamFindingHandedOffLog {
  /** The record (`red_team_findings.id`). */
  findingId: string;
  harborId: string;
  /** Its identity, absent on an ad hoc run's record. */
  identityId?: string | null | undefined;
  repositoryId: string;
  runId: string;
  workstationId: string;
}

/** Converts `RedTeamFindingHandedOffLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingHandedOffLogSerializer = {
  parse(json: any, path = "$"): RedTeamFindingHandedOffLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "finding_id",
        "harbor_id",
        "identity_id",
        "repository_id",
        "run_id",
        "workstation_id",
      ]),
      findingId: decodeString(json["finding_id"], path, "finding_id"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      identityId:
        json["identity_id"] != null
          ? decodeString(json["identity_id"], path, "identity_id")
          : json["identity_id"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
    };
  },

  serialize(value: RedTeamFindingHandedOffLog): any {
    return {
      ...extraProperties(value, [
        "findingId",
        "harborId",
        "identityId",
        "repositoryId",
        "runId",
        "workstationId",
      ]),
      finding_id: value.findingId,
      harbor_id: value.harborId,
      identity_id: value.identityId,
      repository_id: value.repositoryId,
      run_id: value.runId,
      workstation_id: value.workstationId,
    };
  },
};
