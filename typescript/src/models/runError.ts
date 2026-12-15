// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RunErrorCode, RunErrorCodeSerializer } from "./runErrorCode.js";

export interface RunError {
  code: RunErrorCode | (string & {});
  message: string;
}

/** Converts `RunError` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunErrorSerializer = {
  parse(json: any, path = "$"): RunError {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "message"]),
      code: RunErrorCodeSerializer.parse(json["code"], decodePath(path, "code")),
      message: decodeString(json["message"], path, "message"),
    };
  },

  serialize(value: RunError): any {
    return {
      ...extraProperties(value, ["code", "message"]),
      code: RunErrorCodeSerializer.serialize(value.code),
      message: value.message,
    };
  },
};
