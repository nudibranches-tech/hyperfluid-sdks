// this file is @generated
import { decodeString } from "../decode.js";
/** Which of the two records of a change this is. */
export const McpServerChangeOutcome = {
  Attempted: "attempted",
  Failed: "failed",
} as const;
export type McpServerChangeOutcome =
  (typeof McpServerChangeOutcome)[keyof typeof McpServerChangeOutcome];

/** Converts `McpServerChangeOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerChangeOutcomeSerializer = {
  parse(json: any, path = "$"): McpServerChangeOutcome {
    return decodeString(json, path) as McpServerChangeOutcome;
  },

  serialize(value: McpServerChangeOutcome | (string & {})): any {
    return value;
  },
};
