// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * `success` is false when the probe ran and failed; `message` names the step
 * that failed (`endpoint`, `secret`, `bucket`, `list`) and never the key.
 */
export interface TestS3ConnectionResponse {
  message: string;
  success: boolean;
}

/** Converts `TestS3ConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestS3ConnectionResponseSerializer = {
  parse(json: any, path = "$"): TestS3ConnectionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "success"]),
      message: decodeString(json["message"], path, "message"),
      success: decodeBoolean(json["success"], path, "success"),
    };
  },

  serialize(value: TestS3ConnectionResponse): any {
    return {
      ...extraProperties(value, ["message", "success"]),
      message: value.message,
      success: value.success,
    };
  },
};
