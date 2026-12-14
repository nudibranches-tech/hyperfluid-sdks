// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The step of a Journey that goes through a Screen ("J-1 · step 2"). */
export interface JourneyStepRef {
  journey: string;
  /** From 1. */
  step: number;
  title: string;
}

/** Converts `JourneyStepRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const JourneyStepRefSerializer = {
  parse(json: any, path = "$"): JourneyStepRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["journey", "step", "title"]),
      journey: decodeString(json["journey"], path, "journey"),
      step: decodeInteger(json["step"], path, "step"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: JourneyStepRef): any {
    return {
      ...extraProperties(value, ["journey", "step", "title"]),
      journey: value.journey,
      step: value.step,
      title: value.title,
    };
  },
};
