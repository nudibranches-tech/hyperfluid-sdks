// this file is @generated
import { decodeString } from "../decode.js";
/** A decision API a serving exposes (`docs/architecture/decision-models.md` §3). */
export const DecisionSurface = {
  Systemone: "systemone",
  Score: "score",
  ChatLogprobs: "chat-logprobs",
} as const;
export type DecisionSurface = (typeof DecisionSurface)[keyof typeof DecisionSurface];

/** Converts `DecisionSurface` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionSurfaceSerializer = {
  parse(json: any, path = "$"): DecisionSurface {
    return decodeString(json, path) as DecisionSurface;
  },

  serialize(value: DecisionSurface | (string & {})): any {
    return value;
  },
};
