// this file is @generated
import { decodeString } from "../decode.js";
/** The wire protocol a serving actually speaks. */
export const ModelProtocol = {
  Openai: "openai",
  KserveV2: "kserve-v2",
  Unknown: "unknown",
} as const;
export type ModelProtocol = (typeof ModelProtocol)[keyof typeof ModelProtocol];

/** Converts `ModelProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelProtocolSerializer = {
  parse(json: any, path = "$"): ModelProtocol {
    return decodeString(json, path) as ModelProtocol;
  },

  serialize(value: ModelProtocol | (string & {})): any {
    return value;
  },
};
