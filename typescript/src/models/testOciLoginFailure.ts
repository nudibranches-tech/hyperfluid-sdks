// this file is @generated
import { extraProperties } from "../json.js";
import {
  type TestOciLoginFailureReason,
  TestOciLoginFailureReasonSerializer,
} from "./testOciLoginFailureReason.js";

export interface TestOciLoginFailure {
  code: string;
  message: string;
  reason: TestOciLoginFailureReason;
  registry: string;
}

/** Converts `TestOciLoginFailure` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginFailureSerializer = {
  parse(json: any): TestOciLoginFailure {
    return {
      ...extraProperties(json, ["code", "message", "reason", "registry"]),
      code: json["code"],
      message: json["message"],
      reason: TestOciLoginFailureReasonSerializer.parse(json["reason"]),
      registry: json["registry"],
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
