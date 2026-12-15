// this file is @generated
import { decodeString } from "../decode.js";
/** Which stored shape a transcript has. */
export const TranscriptShape = {
  Parts: "parts",
  Code: "code",
} as const;
export type TranscriptShape = (typeof TranscriptShape)[keyof typeof TranscriptShape];

/** Converts `TranscriptShape` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptShapeSerializer = {
  parse(json: any, path = "$"): TranscriptShape {
    return decodeString(json, path) as TranscriptShape;
  },

  serialize(value: TranscriptShape | (string & {})): any {
    return value;
  },
};
