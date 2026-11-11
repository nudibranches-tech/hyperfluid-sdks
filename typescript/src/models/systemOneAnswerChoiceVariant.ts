// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface SystemOneAnswerChoiceVariant {
  /** The most probable choice name (the first one on a tie). */
  choice: string;
  confidence: number;
  /** Every choice of the question, keyed by name, summing to 1. */
  probabilities: { [key: string]: number };
  type: "choice";
}

/** Converts `SystemOneAnswerChoiceVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneAnswerChoiceVariantSerializer = {
  parse(json: any, path = "$"): SystemOneAnswerChoiceVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["choice", "confidence", "probabilities", "type"]),
      choice: decodeString(json["choice"], path, "choice"),
      confidence: decodeNumber(json["confidence"], path, "confidence"),
      probabilities: decodeMap(
        json["probabilities"],
        path,
        "probabilities",
        (entry: any, p: string, key: string) => decodeNumber(entry, p, key)
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "choice")
          : "choice",
    };
  },

  serialize(value: SystemOneAnswerChoiceVariant): any {
    return {
      ...extraProperties(value, ["choice", "confidence", "probabilities", "type"]),
      choice: value.choice,
      confidence: value.confidence,
      probabilities: value.probabilities,
      type: value.type ?? "choice",
    };
  },
};
