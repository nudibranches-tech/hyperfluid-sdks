// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a console session record marks its start or its end. */
export const ConsoleSessionPhase = {
  Opened: "opened",
  Closed: "closed",
} as const;
export type ConsoleSessionPhase =
  (typeof ConsoleSessionPhase)[keyof typeof ConsoleSessionPhase];

/** Converts `ConsoleSessionPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConsoleSessionPhaseSerializer = {
  parse(json: any, path = "$"): ConsoleSessionPhase {
    return decodeString(json, path) as ConsoleSessionPhase;
  },

  serialize(value: ConsoleSessionPhase | (string & {})): any {
    return value;
  },
};
