// this file is @generated
import { decodeString } from "../decode.js";

export const PauseReason = {
  ModelBusy: "model_busy",
  CreditsUnavailable: "credits_unavailable",
} as const;
export type PauseReason = (typeof PauseReason)[keyof typeof PauseReason];

/** Converts `PauseReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const PauseReasonSerializer = {
  parse(json: any, path = "$"): PauseReason {
    return decodeString(json, path) as PauseReason;
  },

  serialize(value: PauseReason | (string & {})): any {
    return value;
  },
};
