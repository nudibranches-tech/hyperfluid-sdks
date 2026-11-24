// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RedTeamSeverityCounts,
  RedTeamSeverityCountsSerializer,
} from "./redTeamSeverityCounts.js";
import {
  type RedTeamVerdictCounts,
  RedTeamVerdictCountsSerializer,
} from "./redTeamVerdictCounts.js";

export interface RedTeamEnvironmentOverview {
  activeRuns: number;
  harborId: string;
  openFindings: RedTeamVerdictCounts;
  openSeverities: RedTeamSeverityCounts;
  repositories: number;
  runsThisMonth: number;
}

/** Converts `RedTeamEnvironmentOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamEnvironmentOverviewSerializer = {
  parse(json: any, path = "$"): RedTeamEnvironmentOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_runs",
        "harbor_id",
        "open_findings",
        "open_severities",
        "repositories",
        "runs_this_month",
      ]),
      activeRuns: decodeInteger(json["active_runs"], path, "active_runs"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      openFindings: RedTeamVerdictCountsSerializer.parse(
        json["open_findings"],
        decodePath(path, "open_findings")
      ),
      openSeverities: RedTeamSeverityCountsSerializer.parse(
        json["open_severities"],
        decodePath(path, "open_severities")
      ),
      repositories: decodeInteger(json["repositories"], path, "repositories"),
      runsThisMonth: decodeInteger(json["runs_this_month"], path, "runs_this_month"),
    };
  },

  serialize(value: RedTeamEnvironmentOverview): any {
    return {
      ...extraProperties(value, [
        "activeRuns",
        "harborId",
        "openFindings",
        "openSeverities",
        "repositories",
        "runsThisMonth",
      ]),
      active_runs: value.activeRuns,
      harbor_id: value.harborId,
      open_findings: RedTeamVerdictCountsSerializer.serialize(value.openFindings),
      open_severities: RedTeamSeverityCountsSerializer.serialize(value.openSeverities),
      repositories: value.repositories,
      runs_this_month: value.runsThisMonth,
    };
  },
};
