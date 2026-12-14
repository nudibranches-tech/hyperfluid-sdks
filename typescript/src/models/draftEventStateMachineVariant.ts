// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
import { type Transition, TransitionSerializer } from "./transition.js";
/** The states the records of an entity go through. */
export interface DraftEventStateMachineVariant {
  capability: string;
  entity: string;
  id: string;
  initial: string;
  op: EditOp | (string & {});
  states: string[];
  transitions: Transition[];
  type: "state_machine";
}

/** Converts `DraftEventStateMachineVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventStateMachineVariantSerializer = {
  parse(json: any, path = "$"): DraftEventStateMachineVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capability",
        "entity",
        "id",
        "initial",
        "op",
        "states",
        "transitions",
        "type",
      ]),
      capability: decodeString(json["capability"], path, "capability"),
      entity: decodeString(json["entity"], path, "entity"),
      id: decodeString(json["id"], path, "id"),
      initial: decodeString(json["initial"], path, "initial"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      states: decodeList(
        json["states"],
        path,
        "states",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      transitions: decodeList(
        json["transitions"],
        path,
        "transitions",
        (item: any, p: string, i: number) =>
          TransitionSerializer.parse(item, decodePath(p, i))
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "state_machine")
          : "state_machine",
    };
  },

  serialize(value: DraftEventStateMachineVariant): any {
    return {
      ...extraProperties(value, [
        "capability",
        "entity",
        "id",
        "initial",
        "op",
        "states",
        "transitions",
        "type",
      ]),
      capability: value.capability,
      entity: value.entity,
      id: value.id,
      initial: value.initial,
      op: EditOpSerializer.serialize(value.op),
      states: value.states,
      transitions: value.transitions.map((item: any) =>
        TransitionSerializer.serialize(item)
      ),
      type: value.type ?? "state_machine",
    };
  },
};
