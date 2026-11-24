// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The prompt to place in the workstation chat's composer (never sent by
 * the console). Markdown: the console's instructions, then every string the
 * audit wrote in one fenced code block whose fence no text inside can
 * close, so the chat renders it as text.
 */
export interface RedTeamHandoffPromptResponse {
  findingId: string;
  prompt: string;
  runId: string;
  workstationId: string;
}

/** Converts `RedTeamHandoffPromptResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamHandoffPromptResponseSerializer = {
  parse(json: any, path = "$"): RedTeamHandoffPromptResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["finding_id", "prompt", "run_id", "workstation_id"]),
      findingId: decodeString(json["finding_id"], path, "finding_id"),
      prompt: decodeString(json["prompt"], path, "prompt"),
      runId: decodeString(json["run_id"], path, "run_id"),
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
    };
  },

  serialize(value: RedTeamHandoffPromptResponse): any {
    return {
      ...extraProperties(value, ["findingId", "prompt", "runId", "workstationId"]),
      finding_id: value.findingId,
      prompt: value.prompt,
      run_id: value.runId,
      workstation_id: value.workstationId,
    };
  },
};
