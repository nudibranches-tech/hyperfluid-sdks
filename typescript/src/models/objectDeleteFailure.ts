// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ObjectDeleteFailure {
  /** The S3 error code, e.g. `AccessDenied`. */
  code?: string | null | undefined;
  key: string;
  message?: string | null | undefined;
}

/** Converts `ObjectDeleteFailure` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectDeleteFailureSerializer = {
  parse(json: any, path = "$"): ObjectDeleteFailure {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "key", "message"]),
      code:
        json["code"] != null ? decodeString(json["code"], path, "code") : json["code"],
      key: decodeString(json["key"], path, "key"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
    };
  },

  serialize(value: ObjectDeleteFailure): any {
    return {
      ...extraProperties(value, ["code", "key", "message"]),
      code: value.code,
      key: value.key,
      message: value.message,
    };
  },
};
