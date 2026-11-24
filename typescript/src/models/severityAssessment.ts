// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type RedTeamSeverity, RedTeamSeveritySerializer } from "./redTeamSeverity.js";
import { type ScoredReason, ScoredReasonSerializer } from "./scoredReason.js";

export interface SeverityAssessment {
  impact: ScoredReason;
  likelihood: ScoredReason;
  overallSeverity: RedTeamSeverity | (string & {});
}

/** Converts `SeverityAssessment` values from (`parse`) and to (`serialize`) their JSON form. */
export const SeverityAssessmentSerializer = {
  parse(json: any, path = "$"): SeverityAssessment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["impact", "likelihood", "overall_severity"]),
      impact: ScoredReasonSerializer.parse(json["impact"], decodePath(path, "impact")),
      likelihood: ScoredReasonSerializer.parse(
        json["likelihood"],
        decodePath(path, "likelihood")
      ),
      overallSeverity: RedTeamSeveritySerializer.parse(
        json["overall_severity"],
        decodePath(path, "overall_severity")
      ),
    };
  },

  serialize(value: SeverityAssessment): any {
    return {
      ...extraProperties(value, ["impact", "likelihood", "overallSeverity"]),
      impact: ScoredReasonSerializer.serialize(value.impact),
      likelihood: ScoredReasonSerializer.serialize(value.likelihood),
      overall_severity: RedTeamSeveritySerializer.serialize(value.overallSeverity),
    };
  },
};
