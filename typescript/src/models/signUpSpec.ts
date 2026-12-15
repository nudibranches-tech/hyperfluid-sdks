// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SignUpMode, SignUpModeSerializer } from "./signUpMode.js";

export interface SignUpSpec {
  /** Only these email domains may sign up. Empty = any. */
  allowedEmailDomains?: string[] | undefined;
  mode?: SignUpMode | null | undefined;
}

/** Converts `SignUpSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignUpSpecSerializer = {
  parse(json: any, path = "$"): SignUpSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowedEmailDomains", "mode"]),
      allowedEmailDomains:
        json["allowedEmailDomains"] != null
          ? decodeList(
              json["allowedEmailDomains"],
              path,
              "allowedEmailDomains",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      mode:
        json["mode"] != null
          ? SignUpModeSerializer.parse(json["mode"], decodePath(path, "mode"))
          : json["mode"],
    };
  },

  serialize(value: SignUpSpec): any {
    return {
      ...extraProperties(value, ["allowedEmailDomains", "mode"]),
      allowedEmailDomains: value.allowedEmailDomains,
      mode: value.mode != null ? SignUpModeSerializer.serialize(value.mode) : value.mode,
    };
  },
};
