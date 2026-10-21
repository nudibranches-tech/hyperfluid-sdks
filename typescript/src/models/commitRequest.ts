// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CommitRequest {
  message: string;
}

/** Converts `CommitRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CommitRequestSerializer = {
  parse(json: any, path = "$"): CommitRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message"]),
      message: decodeString(json["message"], path, "message"),
    };
  },

  serialize(value: CommitRequest): any {
    return {
      ...extraProperties(value, ["message"]),
      message: value.message,
    };
  },
};
