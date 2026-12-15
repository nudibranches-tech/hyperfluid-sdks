// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RunStepState, RunStepStateSerializer } from "./runStepState.js";
/** One line of the agent's own todo list. */
export interface RunStep {
  state: RunStepState | (string & {});
  title: string;
}

/** Converts `RunStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunStepSerializer = {
  parse(json: any, path = "$"): RunStep {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["state", "title"]),
      state: RunStepStateSerializer.parse(json["state"], decodePath(path, "state")),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: RunStep): any {
    return {
      ...extraProperties(value, ["state", "title"]),
      state: RunStepStateSerializer.serialize(value.state),
      title: value.title,
    };
  },
};
