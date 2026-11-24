// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamCoverageCounts,
  RedTeamCoverageCountsSerializer,
} from "./redTeamCoverageCounts.js";

export interface RedTeamCoverageSummaryResponse {
  coverage: RedTeamCoverageCounts;
  runId: string;
}

/** Converts `RedTeamCoverageSummaryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamCoverageSummaryResponseSerializer = {
  parse(json: any, path = "$"): RedTeamCoverageSummaryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["coverage", "run_id"]),
      coverage: RedTeamCoverageCountsSerializer.parse(
        json["coverage"],
        decodePath(path, "coverage")
      ),
      runId: decodeString(json["run_id"], path, "run_id"),
    };
  },

  serialize(value: RedTeamCoverageSummaryResponse): any {
    return {
      ...extraProperties(value, ["coverage", "runId"]),
      coverage: RedTeamCoverageCountsSerializer.serialize(value.coverage),
      run_id: value.runId,
    };
  },
};
