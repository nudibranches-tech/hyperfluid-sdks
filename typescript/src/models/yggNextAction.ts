// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type Assignee, AssigneeSerializer } from "./assignee.js";
import { type Blocker, BlockerSerializer } from "./blocker.js";
import { type NextStep, NextStepSerializer } from "./nextStep.js";
/**
 * The one thing a Change waits for now. `YggNextAction` in the API: the log investigation agent
 * has a `NextAction` of its own.
 */
export interface YggNextAction {
  blockedBy?: Blocker[] | undefined;
  step: NextStep | (string & {});
  /** Who must act; empty while the platform works (a Build, a Preview deploying). */
  who: Assignee[];
}

/** Converts `YggNextAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggNextActionSerializer = {
  parse(json: any, path = "$"): YggNextAction {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["blocked_by", "step", "who"]),
      blockedBy:
        json["blocked_by"] != null
          ? decodeList(
              json["blocked_by"],
              path,
              "blocked_by",
              (item: any, p: string, i: number) =>
                BlockerSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      step: NextStepSerializer.parse(json["step"], decodePath(path, "step")),
      who: decodeList(json["who"], path, "who", (item: any, p: string, i: number) =>
        AssigneeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: YggNextAction): any {
    return {
      ...extraProperties(value, ["blockedBy", "step", "who"]),
      blocked_by:
        value.blockedBy != null
          ? value.blockedBy.map((item: any) => BlockerSerializer.serialize(item))
          : undefined,
      step: NextStepSerializer.serialize(value.step),
      who: value.who.map((item: any) => AssigneeSerializer.serialize(item)),
    };
  },
};
