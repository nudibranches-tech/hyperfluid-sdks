// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface SystemOneAnswerScoreVariant {
  confidence: number;
  /** Level index (`"0"`, `"1"`, …) → the requested level. */
  legend: { [key: string]: unknown };
  /** Level index → probability, summing to 1. */
  probabilities: { [key: string]: number };
  /** Expected level: the probability-weighted average of the level indexes. */
  score: number;
  type: "score";
}

/** Converts `SystemOneAnswerScoreVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneAnswerScoreVariantSerializer = {
  parse(json: any, path = "$"): SystemOneAnswerScoreVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "confidence",
        "legend",
        "probabilities",
        "score",
        "type",
      ]),
      confidence: decodeNumber(json["confidence"], path, "confidence"),
      legend: decodeMap(json["legend"], path, "legend", (entry: any) => entry),
      probabilities: decodeMap(
        json["probabilities"],
        path,
        "probabilities",
        (entry: any, p: string, key: string) => decodeNumber(entry, p, key)
      ),
      score: decodeNumber(json["score"], path, "score"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "score")
          : "score",
    };
  },

  serialize(value: SystemOneAnswerScoreVariant): any {
    return {
      ...extraProperties(value, [
        "confidence",
        "legend",
        "probabilities",
        "score",
        "type",
      ]),
      confidence: value.confidence,
      legend: value.legend,
      probabilities: value.probabilities,
      score: value.score,
      type: value.type ?? "score",
    };
  },
};
