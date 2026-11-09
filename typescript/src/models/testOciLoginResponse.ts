// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type TestOciLoginFailure,
  TestOciLoginFailureSerializer,
} from "./testOciLoginFailure.js";
import {
  type TestOciLoginVerdict,
  TestOciLoginVerdictSerializer,
} from "./testOciLoginVerdict.js";

export interface TestOciLoginResponse {
  failure?: TestOciLoginFailure | null | undefined;
  /**
   * `true` when the registry validated the credentials or accepted the
   * request anonymously; `false` for any structured login failure.
   */
  ok: boolean;
  verdict?: (TestOciLoginVerdict | (string & {})) | null | undefined;
}

/** Converts `TestOciLoginResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginResponseSerializer = {
  parse(json: any, path = "$"): TestOciLoginResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["failure", "ok", "verdict"]),
      failure:
        json["failure"] != null
          ? TestOciLoginFailureSerializer.parse(
              json["failure"],
              decodePath(path, "failure")
            )
          : json["failure"],
      ok: decodeBoolean(json["ok"], path, "ok"),
      verdict:
        json["verdict"] != null
          ? TestOciLoginVerdictSerializer.parse(
              json["verdict"],
              decodePath(path, "verdict")
            )
          : json["verdict"],
    };
  },

  serialize(value: TestOciLoginResponse): any {
    return {
      ...extraProperties(value, ["failure", "ok", "verdict"]),
      failure:
        value.failure != null
          ? TestOciLoginFailureSerializer.serialize(value.failure)
          : value.failure,
      ok: value.ok,
      verdict:
        value.verdict != null
          ? TestOciLoginVerdictSerializer.serialize(value.verdict)
          : value.verdict,
    };
  },
};
