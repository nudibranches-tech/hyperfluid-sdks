// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RedTeamSeverity, RedTeamSeveritySerializer } from "./redTeamSeverity.js";

export interface ScoredReason {
  reason: string;
  score: RedTeamSeverity | (string & {});
}

/** Converts `ScoredReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScoredReasonSerializer = {
  parse(json: any, path = "$"): ScoredReason {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason", "score"]),
      reason: decodeString(json["reason"], path, "reason"),
      score: RedTeamSeveritySerializer.parse(json["score"], decodePath(path, "score")),
    };
  },

  serialize(value: ScoredReason): any {
    return {
      ...extraProperties(value, ["reason", "score"]),
      reason: value.reason,
      score: RedTeamSeveritySerializer.serialize(value.score),
    };
  },
};
