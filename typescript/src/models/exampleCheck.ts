// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CheckStep, CheckStepSerializer } from "./checkStep.js";
import { type Outcome, OutcomeSerializer } from "./outcome.js";
/** The Staging check of an Example. */
export interface ExampleCheck {
  detail?: string | null | undefined;
  outcome: Outcome | (string & {});
  ranAt: Date;
  ranBy: string;
  /** The release the check ran against. */
  release: number;
  /** The step (from 1) that did not pass. */
  step?: number | null | undefined;
  /**
   * Every step that ran, with its request and answer; absent on a run recorded before steps
   * were kept.
   */
  steps?: CheckStep[] | undefined;
}

/** Converts `ExampleCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExampleCheckSerializer = {
  parse(json: any, path = "$"): ExampleCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "detail",
        "outcome",
        "ran_at",
        "ran_by",
        "release",
        "step",
        "steps",
      ]),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      outcome: OutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome")),
      ranAt: decodeDateTime(json["ran_at"], path, "ran_at"),
      ranBy: decodeString(json["ran_by"], path, "ran_by"),
      release: decodeInteger(json["release"], path, "release"),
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

  serialize(value: ExampleCheck): any {
    return {
      ...extraProperties(value, [
        "detail",
        "outcome",
        "ranAt",
        "ranBy",
        "release",
        "step",
        "steps",
      ]),
      detail: value.detail,
      outcome: OutcomeSerializer.serialize(value.outcome),
      ran_at: value.ranAt,
      ran_by: value.ranBy,
      release: value.release,
      step: value.step,
      steps:
        value.steps != null
          ? value.steps.map((item: any) => CheckStepSerializer.serialize(item))
          : undefined,
    };
  },
};
