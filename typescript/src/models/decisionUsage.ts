// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface DecisionUsage {
  decisions: number;
  promptTokens: number;
}

/** Converts `DecisionUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionUsageSerializer = {
  parse(json: any, path = "$"): DecisionUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["decisions", "prompt_tokens"]),
      decisions: decodeInteger(json["decisions"], path, "decisions"),
      promptTokens: decodeInteger(json["prompt_tokens"], path, "prompt_tokens"),
    };
  },

  serialize(value: DecisionUsage): any {
    return {
      ...extraProperties(value, ["decisions", "promptTokens"]),
      decisions: value.decisions,
      prompt_tokens: value.promptTokens,
    };
  },
};
