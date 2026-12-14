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
import { type InstructTarget, InstructTargetSerializer } from "./instructTarget.js";
import {
  type InstructionChoice,
  InstructionChoiceSerializer,
} from "./instructionChoice.js";
import { type InstructionKind, InstructionKindSerializer } from "./instructionKind.js";
import {
  type InstructionRefusal,
  InstructionRefusalSerializer,
} from "./instructionRefusal.js";
import {
  type InstructionRowState,
  InstructionRowStateSerializer,
} from "./instructionRowState.js";
/** `POST …/instructions` (202): the instruction, kept, in `reading`. */
export interface InstructionView {
  /**
   * The Builder's answer, when it was a question (`answered`); its question when it offers
   * `choices`.
   */
  answer?: string | null | undefined;
  at: Date;
  /** Who gave it. */
  by: string;
  changeId: string;
  /** The ways the Builder offers to go, each with what it would need approved. */
  choices: InstructionChoice[];
  /** The choice the person picked, 0-based. */
  chosen?: number | null | undefined;
  /** How many edits wait for the person (`proposed`, `needs_choice`). */
  edits: number;
  error?: InstructionRefusal | null | undefined;
  id: string;
  kind?: (InstructionKind | (string & {})) | null | undefined;
  /** The new Change the edits went into, when the person chose a new change. */
  movedTo?: string | null | undefined;
  /** The run it started (`building`). */
  runId?: string | null | undefined;
  state: InstructionRowState | (string & {});
  target?: InstructTarget | null | undefined;
  /** The Tasks of that run, by key (`t1`). */
  taskKeys: string[];
  text: string;
  updatedAt: Date;
}

/** Converts `InstructionView` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionViewSerializer = {
  parse(json: any, path = "$"): InstructionView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "answer",
        "at",
        "by",
        "change_id",
        "choices",
        "chosen",
        "edits",
        "error",
        "id",
        "kind",
        "moved_to",
        "run_id",
        "state",
        "target",
        "task_keys",
        "text",
        "updated_at",
      ]),
      answer:
        json["answer"] != null
          ? decodeString(json["answer"], path, "answer")
          : json["answer"],
      at: decodeDateTime(json["at"], path, "at"),
      by: decodeString(json["by"], path, "by"),
      changeId: decodeString(json["change_id"], path, "change_id"),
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
      edits: decodeInteger(json["edits"], path, "edits"),
      error:
        json["error"] != null
          ? InstructionRefusalSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      id: decodeString(json["id"], path, "id"),
      kind:
        json["kind"] != null
          ? InstructionKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
      movedTo:
        json["moved_to"] != null
          ? decodeString(json["moved_to"], path, "moved_to")
          : json["moved_to"],
      runId:
        json["run_id"] != null
          ? decodeString(json["run_id"], path, "run_id")
          : json["run_id"],
      state: InstructionRowStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      target:
        json["target"] != null
          ? InstructTargetSerializer.parse(json["target"], decodePath(path, "target"))
          : json["target"],
      taskKeys: decodeList(
        json["task_keys"],
        path,
        "task_keys",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      text: decodeString(json["text"], path, "text"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: InstructionView): any {
    return {
      ...extraProperties(value, [
        "answer",
        "at",
        "by",
        "changeId",
        "choices",
        "chosen",
        "edits",
        "error",
        "id",
        "kind",
        "movedTo",
        "runId",
        "state",
        "target",
        "taskKeys",
        "text",
        "updatedAt",
      ]),
      answer: value.answer,
      at: value.at,
      by: value.by,
      change_id: value.changeId,
      choices: value.choices.map((item: any) =>
        InstructionChoiceSerializer.serialize(item)
      ),
      chosen: value.chosen,
      edits: value.edits,
      error:
        value.error != null
          ? InstructionRefusalSerializer.serialize(value.error)
          : value.error,
      id: value.id,
      kind:
        value.kind != null ? InstructionKindSerializer.serialize(value.kind) : value.kind,
      moved_to: value.movedTo,
      run_id: value.runId,
      state: InstructionRowStateSerializer.serialize(value.state),
      target:
        value.target != null
          ? InstructTargetSerializer.serialize(value.target)
          : value.target,
      task_keys: value.taskKeys,
      text: value.text,
      updated_at: value.updatedAt,
    };
  },
};
