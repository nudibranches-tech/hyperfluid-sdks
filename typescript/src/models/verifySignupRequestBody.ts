// this file is @generated
import { extraProperties } from "../json.js";

export interface VerifySignupRequestBody {
  code: string;
}

/** Converts `VerifySignupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerifySignupRequestBodySerializer = {
  parse(json: any): VerifySignupRequestBody {
    return {
      ...extraProperties(json, ["code"]),
      code: json["code"],
    };
  },

  serialize(value: VerifySignupRequestBody): any {
    return {
      ...extraProperties(value, ["code"]),
      code: value.code,
    };
  },
};
