// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface OpenFlinkSqlSessionResponse {
  sessionId: string;
}

/** Converts `OpenFlinkSqlSessionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenFlinkSqlSessionResponseSerializer = {
  parse(json: any, path = "$"): OpenFlinkSqlSessionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["session_id"]),
      sessionId: decodeString(json["session_id"], path, "session_id"),
    };
  },

  serialize(value: OpenFlinkSqlSessionResponse): any {
    return {
      ...extraProperties(value, ["sessionId"]),
      session_id: value.sessionId,
    };
  },
};
