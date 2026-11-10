// this file is @generated
import { decodeString } from "../decode.js";
/** vLLM runner for a decision serving. */
export const DecisionRunner = {
  Generate: "generate",
  Pooling: "pooling",
} as const;
export type DecisionRunner = (typeof DecisionRunner)[keyof typeof DecisionRunner];

/** Converts `DecisionRunner` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionRunnerSerializer = {
  parse(json: any, path = "$"): DecisionRunner {
    return decodeString(json, path) as DecisionRunner;
  },

  serialize(value: DecisionRunner | (string & {})): any {
    return value;
  },
};
