// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type InstructTarget, InstructTargetSerializer } from "./instructTarget.js";
import {
  type InstructionChoice,
  InstructionChoiceSerializer,
} from "./instructionChoice.js";
import {
  type InstructionRefusal,
  InstructionRefusalSerializer,
} from "./instructionRefusal.js";
import { type InstructionRun, InstructionRunSerializer } from "./instructionRun.js";
import { type InstructionState, InstructionStateSerializer } from "./instructionState.js";
import { type ProposalKind, ProposalKindSerializer } from "./proposalKind.js";
import { type ProposedItemRef, ProposedItemRefSerializer } from "./proposedItemRef.js";
/** One instruction to the Builder and what came of it, the oldest first. */
export interface InstructionEntry {
  /**
   * The Builder's answer, when it was a question (`answered`); its question when it offers
   * `choices`.
   */
  answer?: string | null | undefined;
  /** When it was given. */
  at: Date;
  /** Who gave it. */
  by?: string | null | undefined;
  /**
   * The ways the Builder offers to go, each with what it would need approved; the person picks
   * one (`POST …/instructions/{id}/choose`).
   */
  choices: InstructionChoice[];
  /** The choice the person picked, 0-based. */
  chosen?: number | null | undefined;
  /** How many proposed edits were dropped. */
  dropped: number;
  error?: InstructionRefusal | null | undefined;
  /**
   * The run whose gaps these Spec edits are: no person gave this instruction, the Builder
   * proposed what the Spec lacked for that run's Tasks.
   */
  fromRun?: string | null | undefined;
  /**
   * The kept instruction (W4-E1); absent for one given before instructions were kept, or for a
   * run started without one.
   */
  id?: string | null | undefined;
  /** The items written to the branch for it, by key. */
  kept: string[];
  /** The new Change its edits went into, when the person chose a new change. */
  movedTo?: string | null | undefined;
  /** It is the proposal that waits on the Change now. */
  pending: boolean;
  proposalKind?: (ProposalKind | (string & {})) | null | undefined;
  /** The Spec edits the Builder proposed for it. */
  proposed: ProposedItemRef[];
  run?: InstructionRun | null | undefined;
  state: InstructionState | (string & {});
  target?: InstructTarget | null | undefined;
  /** The person's words; absent for a run started without one (Build it). */
  text?: string | null | undefined;
}

/** Converts `InstructionEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionEntrySerializer = {
  parse(json: any, path = "$"): InstructionEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "answer",
        "at",
        "by",
        "choices",
        "chosen",
        "dropped",
        "error",
        "from_run",
        "id",
        "kept",
        "moved_to",
        "pending",
        "proposal_kind",
        "proposed",
        "run",
        "state",
        "target",
        "text",
      ]),
      answer:
        json["answer"] != null
          ? decodeString(json["answer"], path, "answer")
          : json["answer"],
      at: decodeDateTime(json["at"], path, "at"),
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      choices: decodeList(
        json["choices"],
        path,
        "choices",
        (item: any, p: string, i: number) =>
          InstructionChoiceSerializer.parse(item, decodePath(p, i))
      ),
      chosen:
        json["chosen"] != null
          ? decodeInteger(json["chosen"], path, "chosen")
          : json["chosen"],
      dropped: decodeInteger(json["dropped"], path, "dropped"),
      error:
        json["error"] != null
          ? InstructionRefusalSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      fromRun:
        json["from_run"] != null
          ? decodeString(json["from_run"], path, "from_run")
          : json["from_run"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kept: decodeList(json["kept"], path, "kept", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      movedTo:
        json["moved_to"] != null
          ? decodeString(json["moved_to"], path, "moved_to")
          : json["moved_to"],
      pending: decodeBoolean(json["pending"], path, "pending"),
      proposalKind:
        json["proposal_kind"] != null
          ? ProposalKindSerializer.parse(
              json["proposal_kind"],
              decodePath(path, "proposal_kind")
            )
          : json["proposal_kind"],
      proposed: decodeList(
        json["proposed"],
        path,
        "proposed",
        (item: any, p: string, i: number) =>
          ProposedItemRefSerializer.parse(item, decodePath(p, i))
      ),
      run:
        json["run"] != null
          ? InstructionRunSerializer.parse(json["run"], decodePath(path, "run"))
          : json["run"],
      state: InstructionStateSerializer.parse(json["state"], decodePath(path, "state")),
      target:
        json["target"] != null
          ? InstructTargetSerializer.parse(json["target"], decodePath(path, "target"))
          : json["target"],
      text:
        json["text"] != null ? decodeString(json["text"], path, "text") : json["text"],
    };
  },

  serialize(value: InstructionEntry): any {
    return {
      ...extraProperties(value, [
        "answer",
        "at",
        "by",
        "choices",
        "chosen",
        "dropped",
        "error",
        "fromRun",
        "id",
        "kept",
        "movedTo",
        "pending",
        "proposalKind",
        "proposed",
        "run",
        "state",
        "target",
        "text",
      ]),
      answer: value.answer,
      at: value.at,
      by: value.by,
      choices: value.choices.map((item: any) =>
        InstructionChoiceSerializer.serialize(item)
      ),
      chosen: value.chosen,
      dropped: value.dropped,
      error:
        value.error != null
          ? InstructionRefusalSerializer.serialize(value.error)
          : value.error,
      from_run: value.fromRun,
      id: value.id,
      kept: value.kept,
      moved_to: value.movedTo,
      pending: value.pending,
      proposal_kind:
        value.proposalKind != null
          ? ProposalKindSerializer.serialize(value.proposalKind)
          : value.proposalKind,
      proposed: value.proposed.map((item: any) =>
        ProposedItemRefSerializer.serialize(item)
      ),
      run: value.run != null ? InstructionRunSerializer.serialize(value.run) : value.run,
      state: InstructionStateSerializer.serialize(value.state),
      target:
        value.target != null
          ? InstructTargetSerializer.serialize(value.target)
          : value.target,
      text: value.text,
    };
  },
};
