// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for an export of a Red Team run's findings. The actor is
 * the enclosing request's `oauth_id`.
 */
export interface RedTeamFindingsExportedLog {
  /** How many records the export carried. */
  findings: number;
  /** `sarif` or `json`. */
  format: string;
  harborId: string;
  repositoryId: string;
  runId: string;
}

/** Converts `RedTeamFindingsExportedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingsExportedLogSerializer = {
  parse(json: any, path = "$"): RedTeamFindingsExportedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "findings",
        "format",
        "harbor_id",
        "repository_id",
        "run_id",
      ]),
      findings: decodeInteger(json["findings"], path, "findings"),
      format: decodeString(json["format"], path, "format"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: RedTeamFindingsExportedLog): any {
    return {
      ...extraProperties(value, [
        "findings",
        "format",
        "harborId",
        "repositoryId",
        "runId",
      ]),
      findings: value.findings,
      format: value.format,
      harbor_id: value.harborId,
      repository_id: value.repositoryId,
      run_id: value.runId,
    };
  },
};
