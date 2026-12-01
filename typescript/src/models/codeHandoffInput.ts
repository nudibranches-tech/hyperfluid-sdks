// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The finding a new session is handed (`…/red-team/runs/{run_id}/findings/{finding_id}`). */
export interface CodeHandoffInput {
  /** The record (`RedTeamFindingResponse.id`), not its identity. */
  findingId: string;
  runId: string;
}

/** Converts `CodeHandoffInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeHandoffInputSerializer = {
  parse(json: any, path = "$"): CodeHandoffInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["finding_id", "run_id"]),
      findingId: decodeString(json["finding_id"], path, "finding_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: CodeHandoffInput): any {
    return {
      ...extraProperties(value, ["findingId", "runId"]),
      finding_id: value.findingId,
      run_id: value.runId,
    };
  },
};
