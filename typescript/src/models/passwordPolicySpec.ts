// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface PasswordPolicySpec {
  minLength?: number | null | undefined;
}

/** Converts `PasswordPolicySpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const PasswordPolicySpecSerializer = {
  parse(json: any, path = "$"): PasswordPolicySpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["minLength"]),
      minLength:
        json["minLength"] != null
          ? decodeInteger(json["minLength"], path, "minLength")
          : json["minLength"],
    };
  },

  serialize(value: PasswordPolicySpec): any {
    return {
      ...extraProperties(value, ["minLength"]),
      minLength: value.minLength,
    };
  },
};
