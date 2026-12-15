// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * One step of a written check, as the console will send it: a record an earlier step made is
 * named in the path between braces.
 */
export interface PlannedStep {
  /** The fields the answer must hold, as JSON. */
  expectFields?: string | null | undefined;
  /** The Rule that must refuse the call. */
  expectRule?: string | null | undefined;
  expectStatus: number;
  /** `GET`, `POST` or `PATCH`. */
  method: string;
  path: string;
  /** The JSON body sent; absent on a `GET`. */
  request?: string | null | undefined;
}

/** Converts `PlannedStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlannedStepSerializer = {
  parse(json: any, path = "$"): PlannedStep {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "expect_fields",
        "expect_rule",
        "expect_status",
        "method",
        "path",
        "request",
      ]),
      expectFields:
        json["expect_fields"] != null
          ? decodeString(json["expect_fields"], path, "expect_fields")
          : json["expect_fields"],
      expectRule:
        json["expect_rule"] != null
          ? decodeString(json["expect_rule"], path, "expect_rule")
          : json["expect_rule"],
      expectStatus: decodeInteger(json["expect_status"], path, "expect_status"),
      method: decodeString(json["method"], path, "method"),
      path: decodeString(json["path"], path, "path"),
      request:
        json["request"] != null
          ? decodeString(json["request"], path, "request")
          : json["request"],
    };
  },

  serialize(value: PlannedStep): any {
    return {
      ...extraProperties(value, [
        "expectFields",
        "expectRule",
        "expectStatus",
        "method",
        "path",
        "request",
      ]),
      expect_fields: value.expectFields,
      expect_rule: value.expectRule,
      expect_status: value.expectStatus,
      method: value.method,
      path: value.path,
      request: value.request,
    };
  },
};
