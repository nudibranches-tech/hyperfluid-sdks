// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodeString } from "../decode.js";
/** When a columns-mode scan raises the table's sensitivity. */
export interface DecideSensitivity {
  /** `public`, `internal`, `confidential` or `restricted`. */
  level: string;
  /** Absent means 0.5. */
  minProbability?: number | null | undefined;
  /**
   * Id of a `noul` question; a column passes when its `yes` probability
   * reaches `min_probability`.
   */
  question: string;
}

/** Converts `DecideSensitivity` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecideSensitivitySerializer = {
  parse(json: any, path = "$"): DecideSensitivity {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["level", "min_probability", "question"]),
      level: decodeString(json["level"], path, "level"),
      minProbability:
        json["min_probability"] != null
          ? decodeNumber(json["min_probability"], path, "min_probability")
          : json["min_probability"],
      question: decodeString(json["question"], path, "question"),
    };
  },

  serialize(value: DecideSensitivity): any {
    return {
      ...extraProperties(value, ["level", "minProbability", "question"]),
      level: value.level,
      min_probability: value.minProbability,
      question: value.question,
    };
  },
};
