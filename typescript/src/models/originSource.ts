// this file is @generated
import { decodeString } from "../decode.js";
/** Where a proposal was read. */
export const OriginSource = {
  File: "file",
  Template: "template",
  Access: "access",
  Crawl: "crawl",
  Assistant: "assistant",
} as const;
export type OriginSource = (typeof OriginSource)[keyof typeof OriginSource];

/** Converts `OriginSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const OriginSourceSerializer = {
  parse(json: any, path = "$"): OriginSource {
    return decodeString(json, path) as OriginSource;
  },

  serialize(value: OriginSource | (string & {})): any {
    return value;
  },
};
