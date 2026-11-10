// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TestOciLoginFailureReason,
  TestOciLoginFailureReasonSerializer,
} from "./testOciLoginFailureReason.js";

export interface TestOciLoginFailure {
  code: string;
  message: string;
  reason: TestOciLoginFailureReason | (string & {});
  registry: string;
}

/** Converts `TestOciLoginFailure` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginFailureSerializer = {
  parse(json: any, path = "$"): TestOciLoginFailure {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "message", "reason", "registry"]),
      code: decodeString(json["code"], path, "code"),
      message: decodeString(json["message"], path, "message"),
      reason: TestOciLoginFailureReasonSerializer.parse(
        json["reason"],
        decodePath(path, "reason")
      ),
      registry: decodeString(json["registry"], path, "registry"),
    };
  },

  serialize(value: TestOciLoginFailure): any {
    return {
      ...extraProperties(value, ["code", "message", "reason", "registry"]),
      code: value.code,
      message: value.message,
      reason: TestOciLoginFailureReasonSerializer.serialize(value.reason),
      registry: value.registry,
    };
  },
};
