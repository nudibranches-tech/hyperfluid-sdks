// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AirflowConnectionConditionResponse {
  message?: string | null | undefined;
  reason?: string | null | undefined;
  status: string;
  type: string;
}

/** Converts `AirflowConnectionConditionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowConnectionConditionResponseSerializer = {
  parse(json: any, path = "$"): AirflowConnectionConditionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "reason", "status", "type_"]),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      status: decodeString(json["status"], path, "status"),
      type: decodeString(json["type_"], path, "type_"),
    };
  },

  serialize(value: AirflowConnectionConditionResponse): any {
    return {
      ...extraProperties(value, ["message", "reason", "status", "type"]),
      message: value.message,
      reason: value.reason,
      status: value.status,
      type_: value.type,
    };
  },
};
