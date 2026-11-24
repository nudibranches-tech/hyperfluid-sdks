// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type RedTeamCoverageCounts,
  RedTeamCoverageCountsSerializer,
} from "./redTeamCoverageCounts.js";
import {
  type RedTeamSeverityCounts,
  RedTeamSeverityCountsSerializer,
} from "./redTeamSeverityCounts.js";
import {
  type RedTeamVerdictCounts,
  RedTeamVerdictCountsSerializer,
} from "./redTeamVerdictCounts.js";
/**
 * Counts per verdict, per severity and per coverage status, computed by the
 * console from validated rows (never taken from the bundle). The only shape
 * of a run's results `red_team:read` sees.
 */
export interface RedTeamRunSummary {
  coverage: RedTeamCoverageCounts;
  secretsRedacted: number;
  severities: RedTeamSeverityCounts;
  verdicts: RedTeamVerdictCounts;
}

/** Converts `RedTeamRunSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunSummarySerializer = {
  parse(json: any, path = "$"): RedTeamRunSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "coverage",
        "secrets_redacted",
        "severities",
        "verdicts",
      ]),
      coverage: RedTeamCoverageCountsSerializer.parse(
        json["coverage"],
        decodePath(path, "coverage")
      ),
      secretsRedacted: decodeInteger(json["secrets_redacted"], path, "secrets_redacted"),
      severities: RedTeamSeverityCountsSerializer.parse(
        json["severities"],
        decodePath(path, "severities")
      ),
      verdicts: RedTeamVerdictCountsSerializer.parse(
        json["verdicts"],
        decodePath(path, "verdicts")
      ),
    };
  },

  serialize(value: RedTeamRunSummary): any {
    return {
      ...extraProperties(value, [
        "coverage",
        "secretsRedacted",
        "severities",
        "verdicts",
      ]),
      coverage: RedTeamCoverageCountsSerializer.serialize(value.coverage),
      secrets_redacted: value.secretsRedacted,
      severities: RedTeamSeverityCountsSerializer.serialize(value.severities),
      verdicts: RedTeamVerdictCountsSerializer.serialize(value.verdicts),
    };
  },
};
