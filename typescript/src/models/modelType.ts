// this file is @generated
import { decodeString } from "../decode.js";
/** The type of model being served. */
export const ModelType = {
  Generation: "generation",
  Embedding: "embedding",
  Ocr: "ocr",
  Decision: "decision",
  Transcription: "transcription",
} as const;
export type ModelType = (typeof ModelType)[keyof typeof ModelType];

/** Converts `ModelType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelTypeSerializer = {
  parse(json: any, path = "$"): ModelType {
    return decodeString(json, path) as ModelType;
  },

  serialize(value: ModelType | (string & {})): any {
    return value;
  },
};
