// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The Builder's answer, in plain words. */
export interface DraftReply {
  answer: string;
}

/** Converts `DraftReply` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftReplySerializer = {
  parse(json: any, path = "$"): DraftReply {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["answer"]),
      answer: decodeString(json["answer"], path, "answer"),
    };
  },

  serialize(value: DraftReply): any {
    return {
      ...extraProperties(value, ["answer"]),
      answer: value.answer,
    };
  },
};
