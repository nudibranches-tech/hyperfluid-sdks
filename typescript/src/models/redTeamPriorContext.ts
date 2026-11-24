// this file is @generated
import { decodeString } from "../decode.js";

export const RedTeamPriorContext = {
  None: "none",
  Partial: "partial",
  Full: "full",
} as const;
export type RedTeamPriorContext =
  (typeof RedTeamPriorContext)[keyof typeof RedTeamPriorContext];

/** Converts `RedTeamPriorContext` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamPriorContextSerializer = {
  parse(json: any, path = "$"): RedTeamPriorContext {
    return decodeString(json, path) as RedTeamPriorContext;
  },

  serialize(value: RedTeamPriorContext | (string & {})): any {
    return value;
  },
};
