// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A condition the operator reports on a session. */
export interface CodeSessionConditionDto {
  message?: string | undefined;
  reason: string;
  /** `True`, `False` or `Unknown`. */
  status: string;
  /**
   * `Registered`, `ProfileResolved`, `RepositoriesCloned`,
   * `SetupSucceeded`, `Suspended` or `Ready`.
   */
  type: string;
}

/** Converts `CodeSessionConditionDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionConditionDtoSerializer = {
  parse(json: any, path = "$"): CodeSessionConditionDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "reason", "status", "type"]),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : undefined,
      reason: decodeString(json["reason"], path, "reason"),
      status: decodeString(json["status"], path, "status"),
      type: decodeString(json["type"], path, "type"),
    };
  },

  serialize(value: CodeSessionConditionDto): any {
    return {
      ...extraProperties(value, ["message", "reason", "status", "type"]),
      message: value.message,
      reason: value.reason,
      status: value.status,
      type: value.type,
    };
  },
};
