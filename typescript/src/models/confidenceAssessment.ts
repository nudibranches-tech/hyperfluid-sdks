// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Confidence, ConfidenceSerializer } from "./confidence.js";

export interface ConfidenceAssessment {
  reason: string;
  score: Confidence | (string & {});
}

/** Converts `ConfidenceAssessment` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfidenceAssessmentSerializer = {
  parse(json: any, path = "$"): ConfidenceAssessment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason", "score"]),
      reason: decodeString(json["reason"], path, "reason"),
      score: ConfidenceSerializer.parse(json["score"], decodePath(path, "score")),
    };
  },

  serialize(value: ConfidenceAssessment): any {
    return {
      ...extraProperties(value, ["reason", "score"]),
      reason: value.reason,
      score: ConfidenceSerializer.serialize(value.score),
    };
  },
};
