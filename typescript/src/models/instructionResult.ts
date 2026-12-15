// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InstructionChoice,
  InstructionChoiceSerializer,
} from "./instructionChoice.js";
import {
  type InstructionOutcome,
  InstructionOutcomeSerializer,
} from "./instructionOutcome.js";
import { type PlanView, PlanViewSerializer } from "./planView.js";
import { type ProposalView, ProposalViewSerializer } from "./proposalView.js";
import { type RunView, RunViewSerializer } from "./runView.js";

export interface InstructionResult {
  /**
   * The Builder's answer to a question (`answered`); its question, when it asks one with
   * `choices`.
   */
  answer?: string | null | undefined;
  /** The Change the instruction went into: another one when the person chose a new change. */
  changeId: string;
  /**
   * The ways the Builder offers to go, each with what it would need approved: the person picks
   * one (`answered`). Empty otherwise.
   */
  choices: InstructionChoice[];
  outcome: InstructionOutcome | (string & {});
  plan?: PlanView | null | undefined;
  proposal?: ProposalView | null | undefined;
  run?: RunView | null | undefined;
}

/** Converts `InstructionResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionResultSerializer = {
  parse(json: any, path = "$"): InstructionResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "answer",
        "change_id",
        "choices",
        "outcome",
        "plan",
        "proposal",
        "run",
      ]),
      answer:
        json["answer"] != null
          ? decodeString(json["answer"], path, "answer")
          : json["answer"],
      changeId: decodeString(json["change_id"], path, "change_id"),
      choices: decodeList(
        json["choices"],
        path,
        "choices",
        (item: any, p: string, i: number) =>
          InstructionChoiceSerializer.parse(item, decodePath(p, i))
      ),
      outcome: InstructionOutcomeSerializer.parse(
        json["outcome"],
        decodePath(path, "outcome")
      ),
      plan:
        json["plan"] != null
          ? PlanViewSerializer.parse(json["plan"], decodePath(path, "plan"))
          : json["plan"],
      proposal:
        json["proposal"] != null
          ? ProposalViewSerializer.parse(json["proposal"], decodePath(path, "proposal"))
          : json["proposal"],
      run:
        json["run"] != null
          ? RunViewSerializer.parse(json["run"], decodePath(path, "run"))
          : json["run"],
    };
  },

  serialize(value: InstructionResult): any {
    return {
      ...extraProperties(value, [
        "answer",
        "changeId",
        "choices",
        "outcome",
        "plan",
        "proposal",
        "run",
      ]),
      answer: value.answer,
      change_id: value.changeId,
      choices: value.choices.map((item: any) =>
        InstructionChoiceSerializer.serialize(item)
      ),
      outcome: InstructionOutcomeSerializer.serialize(value.outcome),
      plan: value.plan != null ? PlanViewSerializer.serialize(value.plan) : value.plan,
      proposal:
        value.proposal != null
          ? ProposalViewSerializer.serialize(value.proposal)
          : value.proposal,
      run: value.run != null ? RunViewSerializer.serialize(value.run) : value.run,
    };
  },
};
