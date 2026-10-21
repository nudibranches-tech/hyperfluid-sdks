// this file is @generated
import { decodeString } from "../decode.js";
/** Runtime engine for serving the model. */
export const ModelRuntime = {
  Vllm: "vllm",
  Tgi: "tgi",
  External: "external",
} as const;
export type ModelRuntime =
  | (typeof ModelRuntime)[keyof typeof ModelRuntime]
  | (string & {});

/** Converts `ModelRuntime` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelRuntimeSerializer = {
  parse(json: any, path = "$"): ModelRuntime {
    return decodeString(json, path);
  },

  serialize(value: ModelRuntime): any {
    return value;
  },
};
