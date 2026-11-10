// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodeString } from "../decode.js";
/** One use of a decision model. */
export interface AgentDecisionUseDto {
  /** Shared decision model or flavor name, e.g. `decide-s`. */
  model: string;
  /** Probability to reach, strictly between 0 and 1. Absent = runtime default. */
  threshold?: number | null | undefined;
}

/** Converts `AgentDecisionUseDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentDecisionUseDtoSerializer = {
  parse(json: any, path = "$"): AgentDecisionUseDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["model", "threshold"]),
      model: decodeString(json["model"], path, "model"),
      threshold:
        json["threshold"] != null
          ? decodeNumber(json["threshold"], path, "threshold")
          : json["threshold"],
    };
  },

  serialize(value: AgentDecisionUseDto): any {
    return {
      ...extraProperties(value, ["model", "threshold"]),
      model: value.model,
      threshold: value.threshold,
    };
  },
};
