// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Transition, TransitionSerializer } from "./transition.js";

export interface StateMachine {
  entity: string;
  id: string;
  initial: string;
  states: string[];
  transitions: Transition[];
}

/** Converts `StateMachine` values from (`parse`) and to (`serialize`) their JSON form. */
export const StateMachineSerializer = {
  parse(json: any, path = "$"): StateMachine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entity", "id", "initial", "states", "transitions"]),
      entity: decodeString(json["entity"], path, "entity"),
      id: decodeString(json["id"], path, "id"),
      initial: decodeString(json["initial"], path, "initial"),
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
    };
  },

  serialize(value: StateMachine): any {
    return {
      ...extraProperties(value, ["entity", "id", "initial", "states", "transitions"]),
      entity: value.entity,
      id: value.id,
      initial: value.initial,
      states: value.states,
      transitions: value.transitions.map((item: any) =>
        TransitionSerializer.serialize(item)
      ),
    };
  },
};
