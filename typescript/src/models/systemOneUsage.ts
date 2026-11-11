// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface SystemOneUsage {
  /** Hyperfluid: the number of answered questions, the billed unit. */
  decisions?: number | null | undefined;
  inputTokens: number;
  outputTokens: number;
}

/** Converts `SystemOneUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneUsageSerializer = {
  parse(json: any, path = "$"): SystemOneUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["decisions", "input_tokens", "output_tokens"]),
      decisions:
        json["decisions"] != null
          ? decodeInteger(json["decisions"], path, "decisions")
          : json["decisions"],
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
    };
  },

  serialize(value: SystemOneUsage): any {
    return {
      ...extraProperties(value, ["decisions", "inputTokens", "outputTokens"]),
      decisions: value.decisions,
      input_tokens: value.inputTokens,
      output_tokens: value.outputTokens,
    };
  },
};
