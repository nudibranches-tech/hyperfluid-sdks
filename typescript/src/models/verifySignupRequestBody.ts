// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface VerifySignupRequestBody {
  code: string;
}

/** Converts `VerifySignupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerifySignupRequestBodySerializer = {
  parse(json: any, path = "$"): VerifySignupRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code"]),
      code: decodeString(json["code"], path, "code"),
    };
  },

  serialize(value: VerifySignupRequestBody): any {
    return {
      ...extraProperties(value, ["code"]),
      code: value.code,
    };
  },
};
