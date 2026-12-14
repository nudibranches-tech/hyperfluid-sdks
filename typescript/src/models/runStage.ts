// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where a run is, in the words the Change shows: Preparing workspace, Starting assistant, Writing
 * code, then pushing what it wrote.
 */
export const RunStage = {
  PreparingWorkspace: "preparing_workspace",
  StartingAssistant: "starting_assistant",
  WritingCode: "writing_code",
  Pushing: "pushing",
} as const;
export type RunStage = (typeof RunStage)[keyof typeof RunStage];

/** Converts `RunStage` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunStageSerializer = {
  parse(json: any, path = "$"): RunStage {
    return decodeString(json, path) as RunStage;
  },

  serialize(value: RunStage | (string & {})): any {
    return value;
  },
};
