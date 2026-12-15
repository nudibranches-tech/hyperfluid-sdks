// this file is @generated
import { decodeString } from "../decode.js";

export const RunStepState = {
  Done: "done",
  Active: "active",
  Todo: "todo",
} as const;
export type RunStepState = (typeof RunStepState)[keyof typeof RunStepState];

/** Converts `RunStepState` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunStepStateSerializer = {
  parse(json: any, path = "$"): RunStepState {
    return decodeString(json, path) as RunStepState;
  },

  serialize(value: RunStepState | (string & {})): any {
    return value;
  },
};
