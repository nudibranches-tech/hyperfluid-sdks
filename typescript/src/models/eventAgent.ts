// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The AI that took a step for a person (UX revision 9.9 F4). The step stays the person's (D13.6):
 * this names which AI took it, so the activity reads "Builder · for Gaspard · pushed 3 files"
 * rather than the person's own click.
 */
export const EventAgent = {
  Builder: "builder",
  Assistant: "assistant",
  Planner: "planner",
} as const;
export type EventAgent = (typeof EventAgent)[keyof typeof EventAgent];

/** Converts `EventAgent` values from (`parse`) and to (`serialize`) their JSON form. */
export const EventAgentSerializer = {
  parse(json: any, path = "$"): EventAgent {
    return decodeString(json, path) as EventAgent;
  },

  serialize(value: EventAgent | (string & {})): any {
    return value;
  },
};
