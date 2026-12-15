// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodePath } from "../decode.js";
import { type Assignee, AssigneeSerializer } from "./assignee.js";
import { type NextStep, NextStepSerializer } from "./nextStep.js";
import { type ResolvedApprover, ResolvedApproverSerializer } from "./resolvedApprover.js";
/** What a product waits for: its next step whoever takes it. */
export interface PortfolioWaiting {
  /** On `review`: who gives each approval the catalog's rules still ask, each once. */
  approvers: ResolvedApprover[];
  /** Since when it waits; absent when nothing records it. */
  since?: Date | null | undefined;
  step: NextStep | (string & {});
  /** Who must act (people and teams; the catalog's administrators are in `approvers`). */
  who: Assignee[];
}

/** Converts `PortfolioWaiting` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortfolioWaitingSerializer = {
  parse(json: any, path = "$"): PortfolioWaiting {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approvers", "since", "step", "who"]),
      approvers: decodeList(
        json["approvers"],
        path,
        "approvers",
        (item: any, p: string, i: number) =>
          ResolvedApproverSerializer.parse(item, decodePath(p, i))
      ),
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      step: NextStepSerializer.parse(json["step"], decodePath(path, "step")),
      who: decodeList(json["who"], path, "who", (item: any, p: string, i: number) =>
        AssigneeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: PortfolioWaiting): any {
    return {
      ...extraProperties(value, ["approvers", "since", "step", "who"]),
      approvers: value.approvers.map((item: any) =>
        ResolvedApproverSerializer.serialize(item)
      ),
      since: value.since,
      step: NextStepSerializer.serialize(value.step),
      who: value.who.map((item: any) => AssigneeSerializer.serialize(item)),
    };
  },
};
