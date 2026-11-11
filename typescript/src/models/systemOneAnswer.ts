// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type SystemOneAnswerChoiceVariant,
  SystemOneAnswerChoiceVariantSerializer,
} from "./systemOneAnswerChoiceVariant.js";
import {
  type SystemOneAnswerNoulVariant,
  SystemOneAnswerNoulVariantSerializer,
} from "./systemOneAnswerNoulVariant.js";
import {
  type SystemOneAnswerScoreVariant,
  SystemOneAnswerScoreVariantSerializer,
} from "./systemOneAnswerScoreVariant.js";

export interface SystemOneAnswerChoice extends SystemOneAnswerChoiceVariant {
  type: "choice";
}
export interface SystemOneAnswerNoul extends SystemOneAnswerNoulVariant {
  type: "noul";
}
export interface SystemOneAnswerScore extends SystemOneAnswerScoreVariant {
  type: "score";
}

export type SystemOneAnswer =
  | SystemOneAnswerChoice
  | SystemOneAnswerNoul
  | SystemOneAnswerScore;

/** Converts `SystemOneAnswer` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneAnswerSerializer = {
  parse(json: any, path = "$"): SystemOneAnswer {
    decodeObject(json, path);
    switch (json["type"]) {
      case "choice":
        return {
          ...SystemOneAnswerChoiceVariantSerializer.parse(json, path),
          type: "choice",
        };
      case "noul":
        return {
          ...SystemOneAnswerNoulVariantSerializer.parse(json, path),
          type: "noul",
        };
      case "score":
        return {
          ...SystemOneAnswerScoreVariantSerializer.parse(json, path),
          type: "score",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: SystemOneAnswer): any {
    switch (value.type) {
      case "choice":
        return {
          ...SystemOneAnswerChoiceVariantSerializer.serialize(value),
          type: "choice",
        };
      case "noul":
        return {
          ...SystemOneAnswerNoulVariantSerializer.serialize(value),
          type: "noul",
        };
      case "score":
        return {
          ...SystemOneAnswerScoreVariantSerializer.serialize(value),
          type: "score",
        };
      default:
        return value;
    }
  },
};
