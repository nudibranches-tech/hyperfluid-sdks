// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CheckStep, CheckStepSerializer } from "./checkStep.js";
import { type Outcome, OutcomeSerializer } from "./outcome.js";

export interface CheckResult {
  detail?: string | null | undefined;
  example: string;
  outcome: Outcome | (string & {});
  /** The step (from 1) that did not pass. */
  step?: number | null | undefined;
  /**
   * Every step that ran, in order, with its request and answer; empty on a run recorded before
   * steps were kept, or on a check that could not start.
   */
  steps?: CheckStep[] | undefined;
}

/** Converts `CheckResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckResultSerializer = {
  parse(json: any, path = "$"): CheckResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["detail", "example", "outcome", "step", "steps"]),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      example: decodeString(json["example"], path, "example"),
      outcome: OutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome")),
      step:
        json["step"] != null ? decodeInteger(json["step"], path, "step") : json["step"],
      steps:
        json["steps"] != null
          ? decodeList(json["steps"], path, "steps", (item: any, p: string, i: number) =>
              CheckStepSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: CheckResult): any {
    return {
      ...extraProperties(value, ["detail", "example", "outcome", "step", "steps"]),
      detail: value.detail,
      example: value.example,
      outcome: OutcomeSerializer.serialize(value.outcome),
      step: value.step,
      steps:
        value.steps != null
          ? value.steps.map((item: any) => CheckStepSerializer.serialize(item))
          : undefined,
    };
  },
};
