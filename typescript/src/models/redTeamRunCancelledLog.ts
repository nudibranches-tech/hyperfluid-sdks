// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Audit payload for a cancelled Red Team run. */
export interface RedTeamRunCancelledLog {
  harborId: string;
  repositoryId: string;
  runId: string;
}

/** Converts `RedTeamRunCancelledLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunCancelledLogSerializer = {
  parse(json: any, path = "$"): RedTeamRunCancelledLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "repository_id", "run_id"]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: RedTeamRunCancelledLog): any {
    return {
      ...extraProperties(value, ["harborId", "repositoryId", "runId"]),
      harbor_id: value.harborId,
      repository_id: value.repositoryId,
      run_id: value.runId,
    };
  },
};
