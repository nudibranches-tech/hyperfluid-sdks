// this file is @generated
import { extraProperties } from "../json.js";

export interface CommitRequest {
  message: string;
}

/** Converts `CommitRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CommitRequestSerializer = {
  parse(json: any): CommitRequest {
    return {
      ...extraProperties(json, ["message"]),
      message: json["message"],
    };
  },

  serialize(value: CommitRequest): any {
    return {
      ...extraProperties(value, ["message"]),
      message: value.message,
    };
  },
};
