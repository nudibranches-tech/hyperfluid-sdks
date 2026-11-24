// this file is @generated
import { decodeString } from "../decode.js";

export const RedTeamRunTrigger = {
  Manual: "manual",
  Schedule: "schedule",
  Retest: "retest",
  Api: "api",
} as const;
export type RedTeamRunTrigger =
  (typeof RedTeamRunTrigger)[keyof typeof RedTeamRunTrigger];

/** Converts `RedTeamRunTrigger` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunTriggerSerializer = {
  parse(json: any, path = "$"): RedTeamRunTrigger {
    return decodeString(json, path) as RedTeamRunTrigger;
  },

  serialize(value: RedTeamRunTrigger | (string & {})): any {
    return value;
  },
};
