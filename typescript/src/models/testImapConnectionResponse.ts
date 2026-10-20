// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface TestImapConnectionResponse {
  message: string;
  success: boolean;
}

/** Converts `TestImapConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImapConnectionResponseSerializer = {
  parse(json: any, path = "$"): TestImapConnectionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "success"]),
      message: decodeString(json["message"], path, "message"),
      success: decodeBoolean(json["success"], path, "success"),
    };
  },

  serialize(value: TestImapConnectionResponse): any {
    return {
      ...extraProperties(value, ["message", "success"]),
      message: value.message,
      success: value.success,
    };
  },
};
