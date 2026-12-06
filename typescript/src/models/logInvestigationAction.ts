// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to the run. */
export const LogInvestigationAction = {
  Created: "created",
  Stopped: "stopped",
  Finished: "finished",
  Deleted: "deleted",
  Purged: "purged",
  ModelCall: "model_call",
} as const;
export type LogInvestigationAction =
  (typeof LogInvestigationAction)[keyof typeof LogInvestigationAction];

/** Converts `LogInvestigationAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationActionSerializer = {
  parse(json: any, path = "$"): LogInvestigationAction {
    return decodeString(json, path) as LogInvestigationAction;
  },

  serialize(value: LogInvestigationAction | (string & {})): any {
    return value;
  },
};
