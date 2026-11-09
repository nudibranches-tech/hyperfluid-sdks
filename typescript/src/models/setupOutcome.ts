// this file is @generated
import { decodeString } from "../decode.js";
/** Verdict on the LATEST template-setup run of the workstation's pod. */
export const SetupOutcome = {
  Succeeded: "succeeded",
  Failed: "failed",
  Running: "running",
  Unknown: "unknown",
} as const;
export type SetupOutcome = (typeof SetupOutcome)[keyof typeof SetupOutcome];

/** Converts `SetupOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetupOutcomeSerializer = {
  parse(json: any, path = "$"): SetupOutcome {
    return decodeString(json, path) as SetupOutcome;
  },

  serialize(value: SetupOutcome | (string & {})): any {
    return value;
  },
};
