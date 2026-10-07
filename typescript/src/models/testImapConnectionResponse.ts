// this file is @generated
import { extraProperties } from "../json.js";

export interface TestImapConnectionResponse {
  message: string;
  success: boolean;
}

/** Converts `TestImapConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImapConnectionResponseSerializer = {
  parse(json: any): TestImapConnectionResponse {
    return {
      ...extraProperties(json, ["message", "success"]),
      message: json["message"],
      success: json["success"],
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
