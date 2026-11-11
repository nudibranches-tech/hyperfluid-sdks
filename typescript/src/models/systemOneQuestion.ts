// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type SystemOneQuestionChoiceVariant,
  SystemOneQuestionChoiceVariantSerializer,
} from "./systemOneQuestionChoiceVariant.js";
import {
  type SystemOneQuestionNoulVariant,
  SystemOneQuestionNoulVariantSerializer,
} from "./systemOneQuestionNoulVariant.js";
import {
  type SystemOneQuestionScoreVariant,
  SystemOneQuestionScoreVariantSerializer,
} from "./systemOneQuestionScoreVariant.js";

export interface SystemOneQuestionChoice extends SystemOneQuestionChoiceVariant {
  type: "choice";
}
export interface SystemOneQuestionNoul extends SystemOneQuestionNoulVariant {
  type: "noul";
}
export interface SystemOneQuestionScore extends SystemOneQuestionScoreVariant {
  type: "score";
}

/**
 * `instructions` and every description accept a string, an object or an
 * array; a non-string is read as its JSON text.
 */
export type SystemOneQuestion =
  | SystemOneQuestionChoice
  | SystemOneQuestionNoul
  | SystemOneQuestionScore;

/** Converts `SystemOneQuestion` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneQuestionSerializer = {
  parse(json: any, path = "$"): SystemOneQuestion {
    decodeObject(json, path);
    switch (json["type"]) {
      case "choice":
        return {
          ...SystemOneQuestionChoiceVariantSerializer.parse(json, path),
          type: "choice",
        };
      case "noul":
        return {
          ...SystemOneQuestionNoulVariantSerializer.parse(json, path),
          type: "noul",
        };
      case "score":
        return {
          ...SystemOneQuestionScoreVariantSerializer.parse(json, path),
          type: "score",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: SystemOneQuestion): any {
    switch (value.type) {
      case "choice":
        return {
          ...SystemOneQuestionChoiceVariantSerializer.serialize(value),
          type: "choice",
        };
      case "noul":
        return {
          ...SystemOneQuestionNoulVariantSerializer.serialize(value),
          type: "noul",
        };
      case "score":
        return {
          ...SystemOneQuestionScoreVariantSerializer.serialize(value),
          type: "score",
        };
      default:
        return value;
    }
  },
};
