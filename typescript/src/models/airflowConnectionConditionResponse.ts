// this file is @generated
import { extraProperties } from "../json.js";

export interface AirflowConnectionConditionResponse {
  message?: string | null | undefined;
  reason?: string | null | undefined;
  status: string;
  type: string;
}

/** Converts `AirflowConnectionConditionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowConnectionConditionResponseSerializer = {
  parse(json: any): AirflowConnectionConditionResponse {
    return {
      ...extraProperties(json, ["message", "reason", "status", "type_"]),
      message: json["message"],
      reason: json["reason"],
      status: json["status"],
      type: json["type_"],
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
