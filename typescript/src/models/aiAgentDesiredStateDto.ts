// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether the agent should be running. Stopping and starting is user-driven,
 * exactly like a container app: there is no autoscaler and no wake-on-request,
 * so a stopped agent answers nothing until someone starts it.
 */
export const AiAgentDesiredStateDto = {
  Running: "Running",
  Stopped: "Stopped",
} as const;
export type AiAgentDesiredStateDto =
  | (typeof AiAgentDesiredStateDto)[keyof typeof AiAgentDesiredStateDto]
  | (string & {});

/** Converts `AiAgentDesiredStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentDesiredStateDtoSerializer = {
  parse(json: any, path = "$"): AiAgentDesiredStateDto {
    return decodeString(json, path);
  },

  serialize(value: AiAgentDesiredStateDto): any {
    return value;
  },
};
